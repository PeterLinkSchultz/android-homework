package com.android.main

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.android.main.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {


    private var _binding: ActivityMainBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val timer = binding.timerWidget

        timer.addUpdateListener {
            val time = timer.getState().time
            val hours = getHours(time)
            val minutes = getMinutes(time)
            val seconds = getSeconds(time)
            binding.time.text = resources.getString(
                R.string.time,
                hours.formatString(),
                minutes.formatString(),
                seconds.formatString(),
            )
        }
        binding.startStopButton.setOnClickListener {
            if (timer.getState().isPaused) {
                timer.start()
            } else {
                timer.stop()
            }
            setStartStopButtonText()
        }
        binding.resetButton.setOnClickListener {
            timer.reset()
            setStartStopButtonText()
        }
    }

    private fun setStartStopButtonText() {
        binding.startStopButton.apply {
            if (binding.timerWidget.getState().isPaused) {
                this.text = resources.getString(R.string.start)
            } else {
                this.text = resources.getString(R.string.stop)
            }
        }
    }
}