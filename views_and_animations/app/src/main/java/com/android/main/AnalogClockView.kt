package com.android.main

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Rect
import android.util.AttributeSet
import android.util.Log
import android.util.TypedValue
import android.view.View
import java.util.Calendar
import kotlin.math.cos
import kotlin.math.sin


class AnalogClockView(context: Context, attrs: AttributeSet? = null) : View(context, attrs) {
    private var height = 0
    private var width = 0
    private val clockHours = intArrayOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12)
    private var padding = 0
    private var numeralSpacing = 0
    private var handTruncation = 0
    private var hourHandTruncation = 0
    private var radius = 0
    private val paint = Paint()
    private val rect = Rect()
    private var isInit = false
    private val timerState = TimerState()
    private val calendar = Calendar.getInstance()
    private val updateListeners = mutableListOf<(state: TimeState) -> Unit>()

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        if (!isInit) {
            height = getHeight()
            width = getWidth()
            padding = numeralSpacing + 50 // spacing from the circle border
            val minAttr = height.coerceAtMost(width)
            radius = minAttr / 2 - padding

            // for maintaining different heights among the clock-hands
            handTruncation = minAttr / 20
            hourHandTruncation = minAttr / 10
            isInit = true
            calendar.set(Calendar.HOUR, 1)
            calendar.set(Calendar.MINUTE, 1)
            calendar.set(Calendar.SECOND, 1)
        }

        canvas.drawColor(Color.DKGRAY)
        drawStatic(canvas)
        drawNumbers(canvas)
        drawDynamic(canvas)

        updateListeners.forEach {
            it(timerState.getState())
        }

        postInvalidateDelayed(1000);
        invalidate();
    }

    private fun drawStatic(canvas: Canvas) {
        paint.reset();
        paint.color = Color.WHITE
        paint.style = Paint.Style.STROKE
        paint.strokeWidth = 4f
        paint.isAntiAlias = true
        canvas.drawCircle(width / 2f, height / 2f, radius + padding - 10f, paint);
        /** clock-center */
        paint.style = Paint.Style.FILL
        canvas.drawCircle(width / 2f, height / 2f, 12f, paint);  // the 03 clock hands will be rotated from this center point.
    }

    private fun drawNumbers(canvas: Canvas) {
        val fontSize =
            TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, 14f, resources.displayMetrics)
        paint.textSize = fontSize // set font size (optional)

        for (hour in clockHours) {
            val tmp = hour.toString()
            paint.getTextBounds(tmp, 0, tmp.length, rect) // for circle-wise bounding

            // find the circle-wise (x, y) position as mathematical rule
            val angle = Math.PI / 6 * (hour - 3)
            canvas.drawText(
                hour.toString(),
                ((width / 2f + cos(angle) * radius - rect.width() / 2f).toFloat()),
                ((height / 2f + sin(angle) * radius + rect.height() / 2f).toFloat()), paint
            ) // you can draw dots to denote hours as alternative
        }
    }

    private fun drawDynamic(canvas: Canvas) {
        val time = timerState.getState().time
        var hours = getHours(time)
        val minutes = getMinutes(time)
        val seconds = getSeconds(time)

        hours = if (hours > 12) hours - 12 else hours

        Log.i("Timer", (hours * 5 + (if (minutes == 0L) 0.0 else minutes / 12.0)).toString())
        drawHandLine(
            canvas,
            (hours * 5 + (if (minutes == 0L) .0 else minutes / 12.0)),
            TruncationType.HOUR
        ) // draw hours
        drawHandLine(canvas, minutes.toDouble(), TruncationType.MINUTE) // draw minutes
        drawHandLine(canvas, seconds.toDouble(), TruncationType.SECOND) // draw second
    }

    private fun drawHandLine(canvas: Canvas, moment: Double, truncationType: TruncationType) {
        val angle = Math.PI * moment / 30 - Math.PI / 2

        if (truncationType == TruncationType.SECOND) {
            paint.color = Color.YELLOW
        }
        val handRadius = if (truncationType == TruncationType.HOUR) {
            radius - handTruncation - hourHandTruncation
        } else {
            radius - handTruncation
        }

        canvas.drawLine(
            width / 2f,
            height / 2f,
            (width / 2f + cos(angle) * handRadius).toFloat(),
            (height / 2f + sin(angle) * handRadius).toFloat(),
            paint
        )
    }

    fun addUpdateListener(listener: (state: TimeState) -> Unit) {
        updateListeners.add(listener)
    }

    fun removeUpdateListener(listener: (state: TimeState) -> Unit) {
        updateListeners.removeIf {
            it == listener
        }
    }

    fun start() {
        timerState.startTimer()
    }

    fun stop() {
        timerState.stopTimer()
    }

    fun reset() {
        timerState.resetTimer()
    }

    fun getState() = timerState.getState()
}