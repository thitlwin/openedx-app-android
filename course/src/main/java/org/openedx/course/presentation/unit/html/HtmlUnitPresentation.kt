package org.openedx.course.presentation.unit.html

/**
 * Layout mode for [HtmlUnitFragment]. Cloudflare Stream uses the native video
 * margins (24dp) and strips duplicate XBlock borders/titles in the WebView.
 */
enum class HtmlUnitPresentation {
    DEFAULT,
    CLOUDFLARE_STREAM,
}
