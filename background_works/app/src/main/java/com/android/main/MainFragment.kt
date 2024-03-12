package com.android.main

import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.fragment.app.Fragment
import androidx.work.WorkManager
import com.android.main.databinding.MainFragmentBinding
import java.util.UUID

class MainFragment: Fragment() {

    private var _binding: MainFragmentBinding? = null
    private val binding get() = _binding!!
    private var timeShiftingInSeconds: Long = 0

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = MainFragmentBinding.inflate(inflater, container, false)

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        binding.timePicker.apply {
            setIs24HourView(true)
            hour = 0
            minute = 0
            setOnTimeChangedListener { _, hourOfDay, minute ->
                timeShiftingInSeconds = ((hourOfDay * 60 + minute) * 60).toLong()
            }

        }

        binding.setAlarmButton.setOnClickListener {
            calculateTime()
        }
    }

    private fun calculateTime() {
        val workRequest = CalculateTimeWorker.createWorkRequest(timeShiftingInSeconds)

        observeWork(workRequest.id)
        WorkManager.getInstance(requireContext())
            .beginWith(workRequest)
            .enqueue()
    }

    private fun observeWork(id: UUID) {
        WorkObserver.observe(id, viewLifecycleOwner, requireContext()) {
            val value = it.outputData.getLong(CalculateTimeWorker.TIME_KEY, 0).toString()

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                createAlarmByTime()
            }

            Log.i("Time", value)
            Toast.makeText(requireContext(), "Time is $value", Toast.LENGTH_SHORT).show()
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun createAlarmByTime() {
        val alarm = Alarm(requireContext())
        
        alarm.scheduleAlarmByTime(1L)
    }
}