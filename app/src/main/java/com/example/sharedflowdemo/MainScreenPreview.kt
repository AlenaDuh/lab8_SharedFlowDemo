package com.example.sharedflowdemo

import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.sharedflowdemo.ui.theme.SharedFlowDemoTheme

@Preview(showBackground = true)
@Composable
fun SharedFlowPreview() {
    SharedFlowDemoTheme {
        Surface {
            MessageList(
                messages = listOf(1, 2, 3, 4, 5)
            )
        }
    }
}