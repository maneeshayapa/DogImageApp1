package com.example.dogimageapp1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.dogimageapp1.ui.screens.DogScreen
import com.example.dogimageapp1.ui.theme.DogImageApp1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DogImageApp1Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    DogScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}
