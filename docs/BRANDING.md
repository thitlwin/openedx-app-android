# MyLanGo branding (Android)

This fork applies the [openedx-cms](https://github.com/thitlwin/openedx-cms) marketing site look via a **separate theme directory**, following the upstream [Configuration Management](Documentation/ConfigurationManagement.md) pattern so merges from [openedx/openedx-app-android](https://github.com/openedx/openedx-app-android) stay straightforward.

## How it works

| Setting                                             | Value                                                               |
| --------------------------------------------------- | ------------------------------------------------------------------- |
| `THEME_DIRECTORY` in `default_config/*/config.yaml` | `language-master`                                                   |
| Core overrides                                      | `core/src/language-master/` — `Colors.kt`, logo composables, `res/` |
| App overrides                                       | `app/src/language-master/res/` — splash, launcher icons             |

Gradle reads `THEME_DIRECTORY` at build time and adds:

- `core/src/language-master` as a Java/Kotlin source root (same package paths as `core/src/openedx`)
- `core/src/language-master/res` and `app/src/language-master/res` for resource overlays

The default **`openedx`** theme under `core/src/openedx/` is left unchanged for reference and easier upstream diffs.

## Keep in sync with the marketing site

Design tokens are defined in openedx-cms:

- `src/app/globals.css` — `@theme` colors (`--color-primary`, `--color-secondary`, etc.)
- `public/images/language-master-logo.png` — navbar / auth logo source

When marketing colors change:

1. Update `globals.css` in openedx-cms.
2. Mirror values in `core/src/language-master/org/openedx/core/ui/theme/Colors.kt` and `core/src/language-master/res/values/colors.xml`.
3. Regenerate logo assets if needed: `openedx-cms/scripts/generate-mfe-logo.sh` (or `scripts/update-logo.sh`), then copy into:
   - `core/src/language-master/res/drawable/core_ic_logo.png` — **must** be under `drawable/` (not only `drawable-nodpi/`) so it overrides the stock Open edX `core/src/main/res/drawable/core_ic_logo.xml` used by `LogistrationLogoView` / `SignInLogoView`
   - `app/src/language-master/res/drawable-nodpi/app_splash_logo.png` — splash / launcher foreground

## Build

1. Set `THEME_DIRECTORY: "language-master"` in your environment `config.yaml`.
2. Run `tutor config save` / rebuild, or open the project in Android Studio.
3. Select flavor `develop`, `stage`, or `prod` and build.

## Typography

The marketing site uses **Outfit** (headings) and **Inter** (body). The app still uses the stock Open edX font files under `core/src/main/res/font/`. Adding Google Fonts to `language-master/res/font/` is optional and does not block color/logo alignment.
