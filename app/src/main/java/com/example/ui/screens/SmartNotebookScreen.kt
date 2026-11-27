package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.NotebookEntryEntity
import com.example.ui.components.GermanFlagAccentBar
import com.example.ui.theme.AcademicCrimson
import com.example.ui.theme.AcademyMonoFont
import com.example.ui.theme.BrushedGold
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.OnGoldContainer
import com.example.ui.theme.ParchmentSurface
import com.example.ui.theme.WarmBorder

@Composable
fun SmartNotebookScreen(
    entries: List<NotebookEntryEntity>,
    onSpeakGerman: (String) -> Unit,
    onAddNote: (String, String, String, String, String, String) -> Unit,
    onDeleteNote: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedCategory by remember { mutableStateOf("Todos") }
    var showAddDialog by remember { mutableStateOf(false) }

    val categories = listOf("Todos", "Pronombre", "Regla", "Cultura", "Vocabulario", "Mi Nota")
    val filteredEntries = remember(entries, selectedCategory) {
        if (selectedCategory == "Todos") entries
        else entries.filter { it.category == selectedCategory }
    }

    Box(modifier = modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 88.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 680.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    GermanFlagAccentBar()
                    Text(
                        text = "Cuaderno Inteligente",
                        style = MaterialTheme.typography.headlineMedium,
                        color = ObsidianBlack,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                    Text(
                        text = "Guarda tus reglas de oro, notas culturales y frases personales con pronunciación lista para escuchar.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        categories.forEach { cat ->
                            FilterChip(
                                selected = cat == selectedCategory,
                                onClick = { selectedCategory = cat },
                                label = { Text(cat) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = ObsidianBlack,
                                    selectedLabelColor = BrushedGold
                                )
                            )
                        }
                    }
                }
            }

            if (filteredEntries.isEmpty()) {
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp),
                        colors = CardDefaults.cardColors(containerColor = ParchmentSurface),
                        border = BorderStroke(1.dp, WarmBorder)
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Book,
                                contentDescription = null,
                                tint = AcademicCrimson,
                                modifier = Modifier.size(36.dp)
                            )
                            Text(
                                text = "Aún no hay apuntes en esta categoría",
                                style = MaterialTheme.typography.titleMedium,
                                color = ObsidianBlack
                            )
                            Text(
                                text = "Guarda frases desde el Aula Virtual o crea un apunte propio con el botón +.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            } else {
                items(filteredEntries, key = { it.id }) { entry ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 680.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, WarmBorder)
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(shape = RoundedCornerShape(50), color = GoldContainer) {
                                    Text(
                                        text = entry.category,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = OnGoldContainer,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                                Row {
                                    IconButton(onClick = { onSpeakGerman(entry.germanPhrase) }) {
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                            contentDescription = "Escuchar frase en alemán",
                                            tint = ObsidianBlack
                                        )
                                    }
                                    IconButton(onClick = { onDeleteNote(entry.id) }) {
                                        Icon(
                                            imageVector = Icons.Filled.DeleteOutline,
                                            contentDescription = "Eliminar apunte",
                                            tint = AcademicCrimson
                                        )
                                    }
                                }
                            }
                            Text(
                                text = entry.title,
                                style = MaterialTheme.typography.titleMedium,
                                color = ObsidianBlack
                            )
                            Text(
                                text = entry.germanPhrase,
                                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Bold),
                                color = AcademicCrimson,
                                modifier = Modifier.clickable { onSpeakGerman(entry.germanPhrase) }
                            )
                            if (entry.phoneticGuide.isNotBlank()) {
                                Text(
                                    text = "Sonido: ${entry.phoneticGuide}",
                                    fontFamily = AcademyMonoFont,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Text(
                                text = entry.spanishMeaning,
                                style = MaterialTheme.typography.bodyMedium,
                                color = ObsidianBlack
                            )
                            if (entry.personalNote.isNotBlank()) {
                                Surface(
                                    color = ParchmentSurface,
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = entry.personalNote,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = ObsidianBlack,
                                        modifier = Modifier.padding(8.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        FloatingActionButton(
            onClick = { showAddDialog = true },
            containerColor = AcademicCrimson,
            contentColor = Color.White,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
                .testTag("add_notebook_entry_fab")
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(Icons.Filled.Add, contentDescription = "Nuevo apunte")
                Text("Nuevo apunte", style = MaterialTheme.typography.labelLarge)
            }
        }

        if (showAddDialog) {
            AddNotebookEntryDialog(
                onDismiss = { showAddDialog = false },
                onSave = { title, german, spanish, note ->
                    onAddNote(title, german, spanish, "", note, "Mi Nota")
                    showAddDialog = false
                }
            )
        }
    }
}

@Composable
private fun AddNotebookEntryDialog(
    onDismiss: () -> Unit,
    onSave: (String, String, String, String) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var german by remember { mutableStateOf("") }
    var spanish by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Agregar apunte al cuaderno") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Título breve") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = german,
                    onValueChange = { german = it },
                    label = { Text("Frase o palabra en alemán") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = spanish,
                    onValueChange = { spanish = it },
                    label = { Text("Traducción al español") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = note,
                    onValueChange = { note = it },
                    label = { Text("Nota personal (opcional)") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onSave(title, german, spanish, note) },
                enabled = title.isNotBlank() && german.isNotBlank() && spanish.isNotBlank(),
                colors = ButtonDefaults.buttonColors(containerColor = ObsidianBlack)
            ) {
                Text("Guardar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}
