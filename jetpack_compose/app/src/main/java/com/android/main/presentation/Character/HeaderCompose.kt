package com.android.main.presentation.Character

import android.graphics.BlurMaskFilter
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.android.main.R

@Composable
fun Header(title: String, onClickBack: () -> Unit) {
    val shadowColor = colorResource(R.color.shadow_black)

    Row(
        modifier = Modifier
            .padding(0.dp, 0.dp, 0.dp, 2.dp)
            .background(colorResource(R.color.gray_bg))
            .fillMaxWidth()
            .drawBehind {
                drawIntoCanvas { canvas ->
                    val paint = Paint()
                    paint.asFrameworkPaint().apply {
                        maskFilter = (BlurMaskFilter((2.dp).toPx(), BlurMaskFilter.Blur.NORMAL))
                        color = shadowColor.toArgb()
                    }

                    val leftPixel = (0.dp).toPx()
                    val bottomPixel = size.height - (2.dp).toPx()
                    val topPixel = size.height
                    val rightPixel = size.width

                    canvas.drawRect(
                        left = leftPixel,
                        top = topPixel,
                        right = rightPixel,
                        bottom = bottomPixel,
                        paint = paint,
                    )
                }
            },
        verticalAlignment = Alignment.CenterVertically
    ) {
        TextButton(onClick = {
            onClickBack()
        }) {
            Image(painter = painterResource(id = R.drawable.arrow_back), contentDescription = "")
        }
        Text(text = title, color = Color.White, fontSize = 16.sp)
    }
}