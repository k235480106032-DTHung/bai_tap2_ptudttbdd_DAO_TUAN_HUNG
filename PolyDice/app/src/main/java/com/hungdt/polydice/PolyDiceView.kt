package com.hungdt.polydice

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.CornerPathEffect
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Typeface
import android.util.AttributeSet
import android.view.View
import androidx.core.graphics.ColorUtils
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

class PolyDiceView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private var diceType: DiceType = DiceType.D6
    private var diceColor: Int = Color.parseColor("#1976D2")
    private var diceValue: Int = 6

    private val shapePath = Path()
    private val facetPath = Path()
    private val squareRect = RectF()

    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
    }

    private val borderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeJoin = Paint.Join.ROUND
        strokeCap = Paint.Cap.ROUND
    }

    private val facetPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeJoin = Paint.Join.ROUND
        strokeCap = Paint.Cap.ROUND
    }

    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        textAlign = Paint.Align.CENTER
        typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
    }

    init {
        setLayerType(LAYER_TYPE_SOFTWARE, null)
    }

    fun setDiceType(type: DiceType) {
        if (diceType != type) {
            diceType = type
            invalidate()
        }
    }

    fun setDiceColor(color: Int) {
        if (diceColor != color) {
            diceColor = color
            invalidate()
        }
    }

    fun setDiceValue(value: Int) {
        if (diceValue != value) {
            diceValue = value
            invalidate()
        }
    }

    fun updateDice(type: DiceType, color: Int, value: Int) {
        diceType = type
        diceColor = color
        diceValue = value
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val size = min(width, height).toFloat()
        if (size <= 0f) return

        val cx = width / 2f
        val cy = height / 2f
        val radius = size * 0.40f

        fillPaint.color = diceColor
        fillPaint.setShadowLayer(radius * 0.10f, 0f, radius * 0.06f, Color.argb(75, 0, 0, 0))

        val isLightBg = ColorUtils.calculateLuminance(diceColor) > 0.55
        val contrastColor = if (isLightBg) Color.parseColor("#1C1B1F") else Color.WHITE

        borderPaint.color = ColorUtils.blendARGB(diceColor, Color.BLACK, 0.25f)
        borderPaint.strokeWidth = size * 0.022f

        facetPaint.color = ColorUtils.setAlphaComponent(contrastColor, 75)
        facetPaint.strokeWidth = size * 0.012f

        var textCenterY = cy

        when (diceType) {
            DiceType.D4 -> {
                val triCy = cy + radius * 0.14f
                textCenterY = triCy
                drawD4(canvas, cx, triCy, radius)
            }
            DiceType.D6 -> {
                drawD6(canvas, cx, cy, radius)
            }
            DiceType.D8 -> {
                drawD8(canvas, cx, cy, radius)
            }
            DiceType.D10 -> {
                drawD10(canvas, cx, cy, radius)
            }
            DiceType.D12 -> {
                val pentCy = cy + radius * 0.05f
                textCenterY = pentCy
                drawD12(canvas, cx, pentCy, radius)
            }
            DiceType.D20 -> {
                drawD20(canvas, cx, cy, radius)
            }
        }

        val text = diceValue.toString()
        val textScale = when (diceType) {
            DiceType.D4 -> 0.50f
            DiceType.D10 -> 0.54f
            DiceType.D20 -> if (text.length > 1) 0.48f else 0.56f
            else -> if (text.length > 1) 0.54f else 0.62f
        }

        textPaint.color = contrastColor
        textPaint.textSize = radius * textScale
        textPaint.setShadowLayer(4f, 0f, 2f, Color.argb(100, 0, 0, 0))

        val textY = textCenterY - (textPaint.descent() + textPaint.ascent()) / 2f
        canvas.drawText(text, cx, textY, textPaint)
    }

    private fun drawD4(canvas: Canvas, cx: Float, cy: Float, r: Float) {
        shapePath.reset()
        buildRegularPolygon(shapePath, cx, cy, r, 3, -90.0)

        fillPaint.pathEffect = CornerPathEffect(r * 0.08f)
        borderPaint.pathEffect = CornerPathEffect(r * 0.08f)

        canvas.drawPath(shapePath, fillPaint)
        canvas.drawPath(shapePath, borderPaint)

        fillPaint.pathEffect = null
        borderPaint.pathEffect = null

        facetPath.reset()
        buildRegularPolygon(facetPath, cx, cy, r * 0.80f, 3, -90.0)
        canvas.drawPath(facetPath, facetPaint)
    }

    private fun drawD6(canvas: Canvas, cx: Float, cy: Float, r: Float) {
        val halfSide = r * 0.82f
        val corner = r * 0.24f
        squareRect.set(cx - halfSide, cy - halfSide, cx + halfSide, cy + halfSide)

        canvas.drawRoundRect(squareRect, corner, corner, fillPaint)
        canvas.drawRoundRect(squareRect, corner, corner, borderPaint)

        val inset = halfSide * 0.84f
        squareRect.set(cx - inset, cy - inset, cx + inset, cy + inset)
        canvas.drawRoundRect(squareRect, corner * 0.72f, corner * 0.72f, facetPaint)
    }

    private fun drawD8(canvas: Canvas, cx: Float, cy: Float, r: Float) {
        val halfW = r * 0.84f
        val halfH = r * 1.00f

        shapePath.reset()
        shapePath.moveTo(cx, cy - halfH)
        shapePath.lineTo(cx + halfW, cy)
        shapePath.lineTo(cx, cy + halfH)
        shapePath.lineTo(cx - halfW, cy)
        shapePath.close()

        fillPaint.pathEffect = CornerPathEffect(r * 0.06f)
        borderPaint.pathEffect = CornerPathEffect(r * 0.06f)

        canvas.drawPath(shapePath, fillPaint)
        canvas.drawPath(shapePath, borderPaint)

        fillPaint.pathEffect = null
        borderPaint.pathEffect = null

        facetPath.reset()
        facetPath.moveTo(cx, cy - halfH * 0.76f)
        facetPath.lineTo(cx + halfW * 0.76f, cy)
        facetPath.lineTo(cx, cy + halfH * 0.76f)
        facetPath.lineTo(cx - halfW * 0.76f, cy)
        facetPath.close()
        canvas.drawPath(facetPath, facetPaint)
    }

    private fun drawD10(canvas: Canvas, cx: Float, cy: Float, r: Float) {
        shapePath.reset()
        shapePath.moveTo(cx, cy - r * 1.02f)
        shapePath.lineTo(cx + r * 0.86f, cy - r * 0.08f)
        shapePath.lineTo(cx + r * 0.62f, cy + r * 0.56f)
        shapePath.lineTo(cx, cy + r * 0.94f)
        shapePath.lineTo(cx - r * 0.62f, cy + r * 0.56f)
        shapePath.lineTo(cx - r * 0.86f, cy - r * 0.08f)
        shapePath.close()

        fillPaint.pathEffect = CornerPathEffect(r * 0.06f)
        borderPaint.pathEffect = CornerPathEffect(r * 0.06f)

        canvas.drawPath(shapePath, fillPaint)
        canvas.drawPath(shapePath, borderPaint)

        fillPaint.pathEffect = null
        borderPaint.pathEffect = null

        facetPath.reset()
        facetPath.moveTo(cx, cy - r * 1.02f)
        facetPath.lineTo(cx + r * 0.62f, cy + r * 0.56f)
        facetPath.lineTo(cx, cy + r * 0.94f)
        facetPath.lineTo(cx - r * 0.62f, cy + r * 0.56f)
        facetPath.close()
        canvas.drawPath(facetPath, facetPaint)
    }

    private fun drawD12(canvas: Canvas, cx: Float, cy: Float, r: Float) {
        shapePath.reset()
        buildRegularPolygon(shapePath, cx, cy, r, 5, -90.0)

        fillPaint.pathEffect = CornerPathEffect(r * 0.07f)
        borderPaint.pathEffect = CornerPathEffect(r * 0.07f)

        canvas.drawPath(shapePath, fillPaint)
        canvas.drawPath(shapePath, borderPaint)

        fillPaint.pathEffect = null
        borderPaint.pathEffect = null

        facetPath.reset()
        buildRegularPolygon(facetPath, cx, cy, r * 0.80f, 5, -90.0)
        canvas.drawPath(facetPath, facetPaint)
    }

    private fun drawD20(canvas: Canvas, cx: Float, cy: Float, r: Float) {
        shapePath.reset()
        buildRegularPolygon(shapePath, cx, cy, r, 6, -90.0)

        fillPaint.pathEffect = CornerPathEffect(r * 0.05f)
        borderPaint.pathEffect = CornerPathEffect(r * 0.05f)

        canvas.drawPath(shapePath, fillPaint)
        canvas.drawPath(shapePath, borderPaint)

        fillPaint.pathEffect = null
        borderPaint.pathEffect = null

        val innerR = r * 0.62f
        val vx = FloatArray(6)
        val vy = FloatArray(6)
        for (i in 0 until 6) {
            val rad = Math.toRadians(-90.0 + i * 60.0)
            vx[i] = cx + (r * cos(rad)).toFloat()
            vy[i] = cy + (r * sin(rad)).toFloat()
        }

        val tx0 = cx + (innerR * cos(Math.toRadians(-90.0))).toFloat()
        val ty0 = cy + (innerR * sin(Math.toRadians(-90.0))).toFloat()
        val tx1 = cx + (innerR * cos(Math.toRadians(30.0))).toFloat()
        val ty1 = cy + (innerR * sin(Math.toRadians(30.0))).toFloat()
        val tx2 = cx + (innerR * cos(Math.toRadians(150.0))).toFloat()
        val ty2 = cy + (innerR * sin(Math.toRadians(150.0))).toFloat()

        facetPath.reset()
        facetPath.moveTo(tx0, ty0)
        facetPath.lineTo(tx1, ty1)
        facetPath.lineTo(tx2, ty2)
        facetPath.close()

        facetPath.moveTo(tx0, ty0); facetPath.lineTo(vx[0], vy[0])
        facetPath.moveTo(tx0, ty0); facetPath.lineTo(vx[1], vy[1])
        facetPath.moveTo(tx0, ty0); facetPath.lineTo(vx[5], vy[5])

        facetPath.moveTo(tx1, ty1); facetPath.lineTo(vx[1], vy[1])
        facetPath.moveTo(tx1, ty1); facetPath.lineTo(vx[2], vy[2])
        facetPath.moveTo(tx1, ty1); facetPath.lineTo(vx[3], vy[3])

        facetPath.moveTo(tx2, ty2); facetPath.lineTo(vx[3], vy[3])
        facetPath.moveTo(tx2, ty2); facetPath.lineTo(vx[4], vy[4])
        facetPath.moveTo(tx2, ty2); facetPath.lineTo(vx[5], vy[5])

        canvas.drawPath(facetPath, facetPaint)
    }

    private fun buildRegularPolygon(
        path: Path,
        cx: Float,
        cy: Float,
        radius: Float,
        sides: Int,
        startAngleDeg: Double
    ) {
        val step = 360.0 / sides
        for (i in 0 until sides) {
            val angleRad = Math.toRadians(startAngleDeg + i * step)
            val x = cx + (radius * cos(angleRad)).toFloat()
            val y = cy + (radius * sin(angleRad)).toFloat()
            if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }
        path.close()
    }
}
