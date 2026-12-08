
package com.example.ternakku.ui.screen.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ternakku.data.model.Hewan
import com.example.ternakku.data.model.HewanRequest

@Composable
fun HewanFormDialog(
    hewan: Hewan?,
    onDismiss: () -> Unit,
    onSave: (HewanRequest) -> Unit
) {
    var nama by remember(hewan?.id) {
        mutableStateOf(hewan?.nama ?: "")
    }
    var jenis by remember(hewan?.id) {
        mutableStateOf(hewan?.jenis ?: "")
    }
    var tanggalLahir by remember(hewan?.id) {
        mutableStateOf(hewan?.tanggalLahir ?: "")
    }
    var harga by remember(hewan?.id) {
        mutableStateOf(hewan?.harga?.toString() ?: "")
    }
    var status by remember(hewan?.id) {
        mutableStateOf(hewan?.status ?: "tersedia")
    }
    var error by remember { mutableStateOf<String?>(null) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(if (hewan == null) "Tambah Hewan" else "Edit Hewan")
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = nama,
                    onValueChange = { nama = it },
                    label = { Text("Nama hewan") },
                    singleLine = true
                )

                OutlinedTextField(
                    value = jenis,
                    onValueChange = { jenis = it },
                    label = { Text("Jenis hewan") },
                    singleLine = true
                )

                OutlinedTextField(
                    value = tanggalLahir,
                    onValueChange = { tanggalLahir = it },
                    label = { Text("Tanggal lahir (YYYY-MM-DD)") },
                    singleLine = true
                )

                OutlinedTextField(
                    value = harga,
                    onValueChange = { harga = it },
                    label = { Text("Harga") },
                    singleLine = true
                )

                Text("Status")

                Row {
                    Row {
                        RadioButton(
                            selected = status == "tersedia",
                            onClick = { status = "tersedia" }
                        )
                        Text(
                            "Tersedia",
                            modifier = Modifier.padding(top = 12.dp)
                        )
                    }

                    Spacer(Modifier.width(12.dp))

                    Row {
                        RadioButton(
                            selected = status == "terjual",
                            onClick = { status = "terjual" }
                        )
                        Text(
                            "Terjual",
                            modifier = Modifier.padding(top = 12.dp)
                        )
                    }
                }

                error?.let {
                    Text(
                        it,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    val hargaInt = harga.toIntOrNull()

                    if (nama.isBlank() || jenis.isBlank()) {
                        error = "Nama dan jenis wajib diisi"
                    } else if (hargaInt == null || hargaInt < 0) {
                        error = "Harga harus berupa angka yang valid"
                    } else {
                        val tanggal = tanggalLahir.trim().ifBlank {
                            null
                        }

                        if (tanggal != null &&
                            !tanggal.matches(
                                Regex("\\d{4}-\\d{2}-\\d{2}")
                            )
                        ) {
                            error = "Format tanggal harus YYYY-MM-DD"
                        } else {
                            onSave(
                                HewanRequest(
                                    nama = nama.trim(),
                                    jenis = jenis.trim(),
                                    tanggalLahir = tanggal,
                                    harga = hargaInt,
                                    status = status
                                )
                            )
                        }
                    }
                }
            ) {
                Text("Simpan")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Batal")
            }
        }
    )
}
