package com.example.formulirpendaftaran.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.*

@Composable
fun FormulirPendaftaran() {
    var nama by remember { mutableStateOf("") }
    var jenisKelamin by remember { mutableStateOf("") }
    var statusPerkawinan by remember { mutableStateOf("") }
    var alamat by remember { mutableStateOf("") }
    var showDialog by remember { mutableStateOf(false) }
}
