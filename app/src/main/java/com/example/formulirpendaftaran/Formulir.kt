package com.example.formulirpendaftaran

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.formulirpendaftaran.R

@Composable
fun FormulirPendaftaran() {
    var nama by remember { mutableStateOf("") }
    var jenisKelamin by remember { mutableStateOf("") }
    var statusPerkawinan by remember { mutableStateOf("") }
    var alamat by remember { mutableStateOf("") }
    var showDialog by remember { mutableStateOf(false) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            // Header
            Text(
                text = stringResource(R.string.judul_form),
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            // Card Form
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    // Nama Lengkap
                    Text(
                        text = stringResource(R.string.label_nama).uppercase(),
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    OutlinedTextField(
                        value = nama,
                        onValueChange = { nama = it },
                        placeholder = { Text("Isian nama lengkap") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp),
                        shape = RoundedCornerShape(8.dp)
                    )

                    // Jenis Kelamin
                    Text(
                        text = stringResource(R.string.label_jenis_kelamin).uppercase(),
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp),
                        horizontalArrangement = Arrangement.Start
                    ) {
                        Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                            RadioButton(
                                selected = jenisKelamin == "Laki-laki",
                                onClick = { jenisKelamin = "Laki-laki" }
                            )
                            Text(
                                text = stringResource(R.string.opsi_laki),
                                modifier = Modifier.padding(start = 4.dp)
                            )
                        }

                        Spacer(modifier = Modifier.width(16.dp))

                        Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                            RadioButton(
                                selected = jenisKelamin == "Perempuan",
                                onClick = { jenisKelamin = "Perempuan" }
                            )
                            Text(
                                text = stringResource(R.string.opsi_perempuan),
                                modifier = Modifier.padding(start = 4.dp)
                            )
                        }
                    }

                    // Status Perkawinan
                    Text(
                        text = stringResource(R.string.label_status).uppercase(),
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    Column(modifier = Modifier.padding(bottom = 16.dp)) {
                        Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                            RadioButton(
                                selected = statusPerkawinan == "Janda",
                                onClick = { statusPerkawinan = "Janda" }
                            )
                            Text(
                                text = stringResource(R.string.opsi_janda),
                                modifier = Modifier.padding(start = 4.dp)
                            )
                        }

                        Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                            RadioButton(
                                selected = statusPerkawinan == "Lajang",
                                onClick = { statusPerkawinan = "Lajang" }
                            )
                            Text(
                                text = stringResource(R.string.opsi_lajang),
                                modifier = Modifier.padding(start = 4.dp)
                            )
                        }

                        Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                            RadioButton(
                                selected = statusPerkawinan == "Duda",
                                onClick = { statusPerkawinan = "Duda" }
                            )
                            Text(
                                text = stringResource(R.string.opsi_duda),
                                modifier = Modifier.padding(start = 4.dp)
                            )
                        }
                    }

                    // Alamat
                    Text(
                        text = stringResource(R.string.label_alamat).uppercase(),
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    OutlinedTextField(
                        value = alamat,
                        onValueChange = { alamat = it },
                        placeholder = { Text("Alamat") },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp),
                        shape = RoundedCornerShape(8.dp)
                    )

                    // Submit Button
                    Button(
                        onClick = {
                            if (nama.isNotEmpty() && jenisKelamin.isNotEmpty() &&
                                statusPerkawinan.isNotEmpty() && alamat.isNotEmpty()) {
                                showDialog = true
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp),
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary
                        )
                    ) {
                        Text(
                            text = stringResource(R.string.submit),
                            fontSize = 16.sp
                        )
                    }
                }
            }
        }
    }

    // Dialog Result
    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = {
                Text(text = stringResource(R.string.judul_form))
            },
            text = {
                Column {
                    Text("${stringResource(R.string.hasil_nama)} $nama")
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("${stringResource(R.string.hasil_gender)} $jenisKelamin")
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("${stringResource(R.string.hasil_status)} $statusPerkawinan")
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("${stringResource(R.string.hasil_alamat)} $alamat")
                }
            },
            confirmButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text("OK")
                }
            }
        )
    }
}