// Strip Cloudflare Stream XBlock chrome when embedded in the mobile app WebView.
var css = `
    html, body {
        margin: 0 !important;
        padding: 0 !important;
        background: transparent !important;
        overflow-x: hidden !important;
    }
    .course-wrapper,
    .course-content,
    .sequence,
    .sequence-container,
    .vert,
    .vert-mod,
    .xblock,
    .xblock-student_view {
        margin: 0 !important;
        padding: 0 !important;
        max-width: 100% !important;
        background: transparent !important;
        border: none !important;
        box-shadow: none !important;
    }
    .cfstream-block {
        border: none !important;
        padding: 0 !important;
        margin: 0 !important;
        background: transparent !important;
        border-radius: 0 !important;
    }
    .cfstream-header,
    .cfstream-title,
    .cfstream-help,
    .cfstream-meta {
        display: none !important;
    }
    .cfstream-player-shell {
        width: 100% !important;
        max-width: 100% !important;
        margin: 0 !important;
        border-radius: 0 !important;
        aspect-ratio: 16 / 9;
    }
    .cfstream-iframe {
        display: block !important;
        width: 100% !important;
        height: 100% !important;
    }
    .cfstream-status {
        left: 8px !important;
        bottom: 8px !important;
        font-size: 12px !important;
    }
`;
var head = document.head || document.getElementsByTagName('head')[0];
var style = document.createElement('style');
head.appendChild(style);
style.type = 'text/css';
if (style.styleSheet) {
    style.styleSheet.cssText = css;
} else {
    style.appendChild(document.createTextNode(css));
}
