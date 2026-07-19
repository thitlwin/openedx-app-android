#!/usr/bin/env bash
# Build a signed production App Bundle (.aab) for Google Play.
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
KEY_PROPERTIES="${ROOT_DIR}/key.properties"
OUTPUT_REL="app/build/outputs/bundle/prodRelease/app-prod-release.aab"

cd "${ROOT_DIR}"

if [[ ! -f "${KEY_PROPERTIES}" ]]; then
  cat >&2 <<EOF
error: missing ${KEY_PROPERTIES}

Create an upload keystore (one-time):
  keytool -genkey -v \\
    -keystore "${ROOT_DIR}/upload-keystore.jks" \\
    -keyalg RSA -keysize 2048 -validity 10000 \\
    -alias upload

Copy key.properties.example to key.properties and set:
  storeFile=./upload-keystore.jks
  (path is relative to the project root)

EOF
  exit 1
fi

# shellcheck disable=SC1090
store_file="$(
  awk -F= '/^storeFile=/{sub(/^storeFile=/,""); print; exit}' "${KEY_PROPERTIES}"
)"
if [[ -z "${store_file}" ]]; then
  echo "error: storeFile is not set in ${KEY_PROPERTIES}" >&2
  exit 1
fi
if [[ "${store_file}" != /* ]]; then
  store_file_abs="${ROOT_DIR}/${store_file#./}"
else
  store_file_abs="${store_file}"
fi
if [[ ! -f "${store_file_abs}" ]]; then
  echo "error: keystore not found at ${store_file_abs}" >&2
  echo "Update storeFile in key.properties (relative to project root)." >&2
  exit 1
fi

echo "Building signed production App Bundle (prodRelease)..."
./gradlew :app:bundleProdRelease

OUTPUT_PATH="${ROOT_DIR}/${OUTPUT_REL}"
SYMBOLS_REL="app/build/outputs/native-debug-symbols/prodRelease/native-debug-symbols.zip"
SYMBOLS_PATH="${ROOT_DIR}/${SYMBOLS_REL}"

if [[ -f "${OUTPUT_PATH}" ]]; then
  echo ""
  echo "App Bundle ready:"
  echo "  ${OUTPUT_PATH}"
  if [[ -f "${SYMBOLS_PATH}" ]]; then
    echo ""
    echo "Native debug symbols (optional manual upload in Play Console):"
    echo "  ${SYMBOLS_PATH}"
  fi
  echo ""
  echo "Upload this .aab to Google Play Console (Production track)."
  echo "Bump versionCode in app/build.gradle before each new Play upload."
else
  echo "warning: expected output not found at ${OUTPUT_PATH}" >&2
  echo "Check app/build/outputs/bundle/ for the generated file." >&2
  find "${ROOT_DIR}/app/build/outputs/bundle" -name '*.aab' 2>/dev/null || true
fi
