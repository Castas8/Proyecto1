package com.example.foodapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.foodapp.ui.theme.FoodAppTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FoodAppTheme {
                HomeScreen(userName = "Diego", onLogout = { })
            }
        }
    }
}

//Preview
@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    FoodAppTheme {
        HomeScreen(userName = "Diego", onLogout = { })
    }
}
