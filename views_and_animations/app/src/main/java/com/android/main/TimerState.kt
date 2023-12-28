package com.android.main

import android.os.Handler
import android.os.Looper

class TimerState {

    private var value = 86395L
    private var timerHandler: Handler? = null
    private var isPaused = true

    fun startTimer() {
        isPaused = false
        if (timerHandler == null) {
            timerHandler = Handler(Looper.myLooper()!!)
        }
        timerHandler?.postDelayed(object : Runnable {
            override fun run() {
                if (!isPaused) {
                    if (value == ZERO_LINE) {
                        value = 0
                    } else {
                        value++
                    }
                    timerHandler?.postDelayed(this, 1000)
                }
            }
        }, 1000)
    }

    fun stopTimer() {
        isPaused = true
        timerHandler = null
    }
    fun resetTimer() {
        isPaused = true
        timerHandler = null
        value = 0
    }

    fun getState(): TimeState {
        return TimeState(value, isPaused)
    }

    companion object {
        private const val ZERO_LINE = 86399L
    }
}