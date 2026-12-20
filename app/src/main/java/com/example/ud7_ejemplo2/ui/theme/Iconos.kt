package com.example.ud7_ejemplo2.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

@Suppress("CheckReturnValue")
public val home: ImageVector
    get() {
        if (_home != null) {
            return _home!!
        }
        _home =
            ImageVector.Builder(
                name = "home",
                defaultWidth = 24.dp,
                defaultHeight = 24.dp,
                viewportWidth = 24f,
                viewportHeight = 24f,
            )
                .apply {
                    path(
                        fill = SolidColor(Color.Black),
                        fillAlpha = 1f,
                        stroke = null,
                        strokeAlpha = 1f,
                        strokeLineWidth = 1f,
                        strokeLineCap = StrokeCap.Butt,
                        strokeLineJoin = StrokeJoin.Bevel,
                        strokeLineMiter = 1f,
                        pathFillType = PathFillType.Companion.NonZero,
                    ) {
                        moveTo(6f, 19f)
                        horizontalLineTo(9f)
                        verticalLineTo(13f)
                        horizontalLineToRelative(6f)
                        verticalLineToRelative(6f)
                        horizontalLineToRelative(3f)
                        verticalLineTo(10f)
                        lineTo(12f, 5.5f)
                        lineTo(6f, 10f)
                        verticalLineToRelative(9f)
                        close()
                        moveTo(4f, 21f)
                        verticalLineTo(9f)
                        lineTo(12f, 3f)
                        lineToRelative(8f, 6f)
                        verticalLineTo(21f)
                        horizontalLineTo(13f)
                        verticalLineTo(15f)
                        horizontalLineTo(11f)
                        verticalLineToRelative(6f)
                        horizontalLineTo(4f)
                        close()
                        moveToRelative(8f, -8.75f)
                        close()
                    }
                }
                .build()
        return _home!!
    }

private var _home: ImageVector? = null

@Suppress("CheckReturnValue")
public val home_filled: ImageVector
    get() {
        if (_home_filled != null) {
            return _home_filled!!
        }
        _home_filled =
            ImageVector.Builder(
                name = "home",
                defaultWidth = 24.dp,
                defaultHeight = 24.dp,
                viewportWidth = 24f,
                viewportHeight = 24f,
            )
                .apply {
                    path(
                        fill = SolidColor(Color.Black),
                        fillAlpha = 1f,
                        stroke = null,
                        strokeAlpha = 1f,
                        strokeLineWidth = 1f,
                        strokeLineCap = StrokeCap.Butt,
                        strokeLineJoin = StrokeJoin.Bevel,
                        strokeLineMiter = 1f,
                        pathFillType = PathFillType.Companion.NonZero,
                    ) {
                        moveTo(4f, 21f)
                        verticalLineTo(9f)
                        lineTo(12f, 3f)
                        lineToRelative(8f, 6f)
                        verticalLineTo(21f)
                        horizontalLineTo(14f)
                        verticalLineTo(14f)
                        horizontalLineTo(10f)
                        verticalLineToRelative(7f)
                        horizontalLineTo(4f)
                        close()
                    }
                }
                .build()
        return _home_filled!!
    }

private var _home_filled: ImageVector? = null

@Suppress("CheckReturnValue")
public val location_on: ImageVector
    get() {
        if (_location_on != null) {
            return _location_on!!
        }
        _location_on =
            ImageVector.Builder(
                name = "location_on",
                defaultWidth = 24.dp,
                defaultHeight = 24.dp,
                viewportWidth = 24f,
                viewportHeight = 24f,
            )
                .apply {
                    path(
                        fill = SolidColor(Color.Black),
                        fillAlpha = 1f,
                        stroke = null,
                        strokeAlpha = 1f,
                        strokeLineWidth = 1f,
                        strokeLineCap = StrokeCap.Butt,
                        strokeLineJoin = StrokeJoin.Bevel,
                        strokeLineMiter = 1f,
                        pathFillType = PathFillType.Companion.NonZero,
                    ) {
                        moveTo(13.41f, 11.41f)
                        quadTo(14f, 10.83f, 14f, 10f)
                        quadTo(14f, 9.17f, 13.41f, 8.59f)
                        reflectiveQuadTo(12f, 8f)
                        reflectiveQuadTo(10.59f, 8.59f)
                        reflectiveQuadTo(10f, 10f)
                        reflectiveQuadToRelative(0.59f, 1.41f)
                        reflectiveQuadTo(12f, 12f)
                        reflectiveQuadToRelative(1.41f, -0.59f)
                        close()
                        moveTo(12f, 19.35f)
                        quadToRelative(3.05f, -2.8f, 4.53f, -5.09f)
                        quadTo(18f, 11.98f, 18f, 10.2f)
                        quadTo(18f, 7.47f, 16.26f, 5.74f)
                        quadTo(14.53f, 4f, 12f, 4f)
                        reflectiveQuadTo(7.74f, 5.74f)
                        quadTo(6f, 7.47f, 6f, 10.2f)
                        quadToRelative(0f, 1.78f, 1.48f, 4.06f)
                        reflectiveQuadTo(12f, 19.35f)
                        close()
                        moveTo(12f, 22f)
                        quadTo(7.98f, 18.58f, 5.99f, 15.64f)
                        reflectiveQuadTo(4f, 10.2f)
                        quadTo(4f, 6.45f, 6.41f, 4.22f)
                        reflectiveQuadTo(12f, 2f)
                        reflectiveQuadToRelative(5.59f, 2.22f)
                        reflectiveQuadTo(20f, 10.2f)
                        quadToRelative(0f, 2.5f, -1.99f, 5.44f)
                        quadTo(16.03f, 18.58f, 12f, 22f)
                        close()
                        moveTo(12f, 10f)
                        close()
                    }
                }
                .build()
        return _location_on!!
    }

private var _location_on: ImageVector? = null

@Suppress("CheckReturnValue")
public val location_on_filled: ImageVector
    get() {
        if (_location_on_filled != null) {
            return _location_on_filled!!
        }
        _location_on_filled =
            ImageVector.Builder(
                name = "location_on",
                defaultWidth = 24.dp,
                defaultHeight = 24.dp,
                viewportWidth = 24f,
                viewportHeight = 24f,
            )
                .apply {
                    path(
                        fill = SolidColor(Color.Black),
                        fillAlpha = 1f,
                        stroke = null,
                        strokeAlpha = 1f,
                        strokeLineWidth = 1f,
                        strokeLineCap = StrokeCap.Butt,
                        strokeLineJoin = StrokeJoin.Bevel,
                        strokeLineMiter = 1f,
                        pathFillType = PathFillType.Companion.NonZero,
                    ) {
                        moveTo(13.41f, 11.41f)
                        quadTo(14f, 10.83f, 14f, 10f)
                        quadTo(14f, 9.17f, 13.41f, 8.59f)
                        reflectiveQuadTo(12f, 8f)
                        reflectiveQuadTo(10.59f, 8.59f)
                        reflectiveQuadTo(10f, 10f)
                        reflectiveQuadToRelative(0.59f, 1.41f)
                        reflectiveQuadTo(12f, 12f)
                        reflectiveQuadToRelative(1.41f, -0.59f)
                        close()
                        moveTo(12f, 22f)
                        quadTo(7.98f, 18.58f, 5.99f, 15.64f)
                        reflectiveQuadTo(4f, 10.2f)
                        quadTo(4f, 6.45f, 6.41f, 4.22f)
                        reflectiveQuadTo(12f, 2f)
                        reflectiveQuadToRelative(5.59f, 2.22f)
                        reflectiveQuadTo(20f, 10.2f)
                        quadToRelative(0f, 2.5f, -1.99f, 5.44f)
                        quadTo(16.03f, 18.58f, 12f, 22f)
                        close()
                    }
                }
                .build()
        return _location_on_filled!!
    }

private var _location_on_filled: ImageVector? = null

@Suppress("CheckReturnValue")
public val mail: ImageVector
    get() {
        if (_mail != null) {
            return _mail!!
        }
        _mail =
            ImageVector.Builder(
                name = "mail",
                defaultWidth = 24.dp,
                defaultHeight = 24.dp,
                viewportWidth = 24f,
                viewportHeight = 24f,
            )
                .apply {
                    path(
                        fill = SolidColor(Color.Black),
                        fillAlpha = 1f,
                        stroke = null,
                        strokeAlpha = 1f,
                        strokeLineWidth = 1f,
                        strokeLineCap = StrokeCap.Butt,
                        strokeLineJoin = StrokeJoin.Bevel,
                        strokeLineMiter = 1f,
                        pathFillType = PathFillType.Companion.NonZero,
                    ) {
                        moveTo(4f, 20f)
                        quadTo(3.18f, 20f, 2.59f, 19.41f)
                        reflectiveQuadTo(2f, 18f)
                        verticalLineTo(6f)
                        quadTo(2f, 5.18f, 2.59f, 4.59f)
                        reflectiveQuadTo(4f, 4f)
                        horizontalLineTo(20f)
                        quadToRelative(0.83f, 0f, 1.41f, 0.59f)
                        quadTo(22f, 5.18f, 22f, 6f)
                        verticalLineTo(18f)
                        quadToRelative(0f, 0.82f, -0.59f, 1.41f)
                        reflectiveQuadTo(20f, 20f)
                        horizontalLineTo(4f)
                        close()
                        moveToRelative(8f, -7f)
                        lineTo(4f, 8f)
                        verticalLineTo(18f)
                        horizontalLineTo(20f)
                        verticalLineTo(8f)
                        lineToRelative(-8f, 5f)
                        close()
                        moveToRelative(0f, -2f)
                        lineTo(20f, 6f)
                        horizontalLineTo(4f)
                        lineToRelative(8f, 5f)
                        close()
                        moveTo(4f, 8f)
                        verticalLineTo(6f)
                        verticalLineTo(8f)
                        verticalLineTo(18f)
                        verticalLineTo(8f)
                        close()
                    }
                }
                .build()
        return _mail!!
    }

private var _mail: ImageVector? = null

@Suppress("CheckReturnValue")
public val mail_filled: ImageVector
    get() {
        if (_mail_filled != null) {
            return _mail_filled!!
        }
        _mail_filled =
            ImageVector.Builder(
                name = "mail",
                defaultWidth = 24.dp,
                defaultHeight = 24.dp,
                viewportWidth = 24f,
                viewportHeight = 24f,
            )
                .apply {
                    path(
                        fill = SolidColor(Color.Black),
                        fillAlpha = 1f,
                        stroke = null,
                        strokeAlpha = 1f,
                        strokeLineWidth = 1f,
                        strokeLineCap = StrokeCap.Butt,
                        strokeLineJoin = StrokeJoin.Bevel,
                        strokeLineMiter = 1f,
                        pathFillType = PathFillType.Companion.NonZero,
                    ) {
                        moveTo(4f, 20f)
                        quadTo(3.18f, 20f, 2.59f, 19.41f)
                        reflectiveQuadTo(2f, 18f)
                        verticalLineTo(6f)
                        quadTo(2f, 5.18f, 2.59f, 4.59f)
                        reflectiveQuadTo(4f, 4f)
                        horizontalLineTo(20f)
                        quadToRelative(0.83f, 0f, 1.41f, 0.59f)
                        quadTo(22f, 5.18f, 22f, 6f)
                        verticalLineTo(18f)
                        quadToRelative(0f, 0.82f, -0.59f, 1.41f)
                        reflectiveQuadTo(20f, 20f)
                        horizontalLineTo(4f)
                        close()
                        moveToRelative(8f, -7f)
                        lineTo(20f, 8f)
                        verticalLineTo(6f)
                        lineToRelative(-8f, 5f)
                        lineTo(4f, 6f)
                        verticalLineTo(8f)
                        lineToRelative(8f, 5f)
                        close()
                    }
                }
                .build()
        return _mail_filled!!
    }

private var _mail_filled: ImageVector? = null
