package com.example.formulirpendaftaran

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import com.example.formulirpendaftaran.ui.theme.FormulirPendaftaran
import com.example.formulirpendaftaran.ui.theme.FormulirPendaftaranTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FormulirPendaftaranTheme {
                Surface {
                    FormulirPendaftaran()
                }
            }
        }
    }
}