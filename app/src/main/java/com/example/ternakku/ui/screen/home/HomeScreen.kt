
package com.example.ternakku.ui.screen.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ternakku.data.model.Hewan
import com.example.ternakku.viewmodel.HewanViewModel
import java.text.NumberFormat
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    token: String,
    username: String?,
    viewModel: HewanViewModel,
    onLogout: () -> Unit
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    var showForm by remember { mutableStateOf(false) }
    var selectedHewan by remember { mutableStateOf<Hewan?>(null) }
    var deleteTarget by remember { mutableStateOf<Hewan?>(null) }

    LaunchedEffect(token) {
        viewModel.loadHewan(token)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("TernakKU")
                },
                actions = {
                    TextButton(onClick = onLogout) {
                        Text("Logout")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    selectedHewan = null
                    showForm = true
                }
            ) {
                Text("+")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Text(
                text = "Selamat datang, ${username ?: "Pengguna"}",
                style = MaterialTheme.typography.titleLarge
            )

            Text("Kelola data hewan ternak Anda.")

            Spacer(modifier = Modifier.height(16.dp))

            state.errorMessage?.let {
                Text(
                    text = it,
                    color = MaterialTheme.colorScheme.error
                )
            }

            state.successMessage?.let {
                Text(
                    text = it,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            if (state.isLoading) {
                LinearProgressIndicator(
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Daftar Hewan",
                    style = MaterialTheme.typography.titleMedium
                )

                TextButton(
                    onClick = {
                        viewModel.loadHewan(token)
                    }
                ) {
                    Text("Muat ulang")
                }
            }

            if (!state.isLoading && state.hewanList.isEmpty()) {
                Text("Belum ada data hewan. Tekan + untuk menambahkan.")
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(
                    items = state.hewanList,
                    key = { it.id }
                ) { hewan ->
                    HewanCard(
                        hewan = hewan,
                        onEdit = {
                            selectedHewan = hewan
                            showForm = true
                        },
                        onDelete = {
                            deleteTarget = hewan
                        }
                    )
                }
            }
        }
    }

    if (showForm) {
        HewanFormDialog(
            hewan = selectedHewan,
            onDismiss = {
                showForm = false
            },
            onSave = { request ->
                viewModel.simpanHewan(
                    token = token,
                    id = selectedHewan?.id,
                    request = request
                )
                showForm = false
            }
        )
    }

    deleteTarget?.let { hewan ->
        AlertDialog(
            onDismissRequest = {
                deleteTarget = null
            },
            title = {
                Text("Hapus data")
            },
            text = {
                Text("Yakin ingin menghapus ${hewan.nama}?")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.hapusHewan(token, hewan.id)
                        deleteTarget = null
                    }
                ) {
                    Text("Hapus")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        deleteTarget = null
                    }
                ) {
                    Text("Batal")
                }
            }
        )
    }
}

@Composable
private fun HewanCard(
    hewan: Hewan,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    val rupiah = NumberFormat.getCurrencyInstance(
        Locale("id", "ID")
    ).format(hewan.harga)

    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = hewan.nama,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text("Jenis: ${hewan.jenis}")
            Text("Tanggal lahir: ${hewan.tanggalLahir ?: "-"}")
            Text("Harga: $rupiah")
            Text("Status: ${hewan.status}")

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(onClick = onEdit) {
                    Text("Edit")
                }

                TextButton(onClick = onDelete) {
                    Text("Hapus")
                }
            }
        }
    }
}
