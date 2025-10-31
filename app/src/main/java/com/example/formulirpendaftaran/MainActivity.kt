package com.example.formulirpendaftaran

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.formulirpendaftaran.ui.theme.FormulirPendaftaranScreen
import com.example.formulirpendaftaran.ui.theme.FormulirPendaftaranTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FormulirPendaftaranTheme {
                FormulirPendaftaranScreen()
            }
        }
    }
}