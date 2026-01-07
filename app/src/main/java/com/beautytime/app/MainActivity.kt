package com.beautytime.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.beautytime.app.ui.navigation.AppNavigation
import com.beautytime.app.ui.theme.BeautyTimeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BeautyTimeTheme {
                AppNavigation()
            }
        }
    }
}
