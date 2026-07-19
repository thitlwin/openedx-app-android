package org.openedx.core.ui.theme

import androidx.compose.foundation.shape.CornerSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Shapes
import androidx.compose.ui.unit.dp

val defaultAppShapes = AppShapes(
    material = Shapes(
        small = RoundedCornerShape(4.dp),
        medium = RoundedCornerShape(8.dp),
        large = RoundedCornerShape(0.dp)
    ),
    buttonShape = RoundedCornerShape(12.dp),
    navigationButtonShape = RoundedCornerShape(12.dp),
    textFieldShape = RoundedCornerShape(CornerSize(12.dp)),
    screenBackgroundShape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
    cardShape = RoundedCornerShape(16.dp),
    screenBackgroundShapeFull = RoundedCornerShape(24.dp),
    courseImageShape = RoundedCornerShape(12.dp),
    dialogShape = RoundedCornerShape(24.dp),
    sectionCardShape = RoundedCornerShape(8.dp),
    videoPreviewShape = RoundedCornerShape(12.dp),
)
