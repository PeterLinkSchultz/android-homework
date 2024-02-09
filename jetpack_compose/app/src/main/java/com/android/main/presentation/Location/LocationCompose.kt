package com.android.main.presentation.Location

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import com.android.main.data.dto.LocationDetailDto


@Composable
fun LocationItem(location: LocationDetailDto) {
    Row(
        modifier = Modifier
            .background(Color.Gray)
            .fillMaxWidth()
    ) {
        LocationName(name = location.name)
    }
}

@Composable
fun LocationName(name: String) {
    Text(
        style = TextStyle(color = Color.White),
        text = name,
        modifier = Modifier
            .padding(16.dp)
    )
}
