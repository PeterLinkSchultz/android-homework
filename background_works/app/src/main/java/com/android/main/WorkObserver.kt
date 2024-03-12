package com.android.main

import android.content.Context
import android.util.Log
import androidx.lifecycle.LifecycleOwner
import androidx.work.WorkInfo
import androidx.work.WorkManager
import java.util.UUID

object WorkObserver {
    fun observe(id: UUID, lifecycleOwner: LifecycleOwner, context: Context, callback: (workInfo: WorkInfo) -> Unit) {
        WorkManager.getInstance(context).getWorkInfoByIdLiveData(id)
            .observe(lifecycleOwner) { workInfo: WorkInfo? ->
                workInfo?.let {
                    if (it.state === WorkInfo.State.SUCCEEDED) {
                        callback(workInfo)
                    }
                }
            }
    }
}