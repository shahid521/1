package com.dara.helper.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TermuxConsoleDrawer(
    terminalOutput: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .height(220.dp)
            .background(Color.Black, RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
            .padding(8.dp)
    ) {
        Text(
            text = "TERMUX ENGINE CONSOLE",
            color = Color.Gray,
            fontSize = 11.sp,
            modifier = Modifier.padding(bottom = 4.dp)
        )

        Text(
            text = terminalOutput.ifBlank { "Shell ready" },
            color = Color(0xFF00FF66),
            fontSize = 11.sp,
            modifier = Modifier.fillMaxSize()
        )
    }
}
