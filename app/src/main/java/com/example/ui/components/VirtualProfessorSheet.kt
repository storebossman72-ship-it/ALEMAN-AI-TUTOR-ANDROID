package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.domain.model.TutorChatMessage
import com.example.ui.theme.AcademicCrimson
import com.example.ui.theme.BrushedGold
import com.example.ui.theme.CrimsonSoft
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.IvoryCanvas
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.OnGoldContainer
import com.example.ui.theme.ParchmentSurface
import com.example.ui.theme.WarmBorder

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun VirtualProfessorSheet(
    messages: List<TutorChatMessage>,
    isResponding: Boolean,
    onDismiss: () -> Unit,
    onSendQuestion: (String) -> Unit,
    onSpeakSpanish: (String) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var inputText by remember { mutableStateOf("") }

    val quickPrompts = listOf(
        "Explícamelo de otra forma más sencilla",
        "¿Por qué hay tres 'sie' en alemán?",
        "¿Cuándo es ofensivo usar 'du'?",
        "Dame 3 ejemplos reales con 'wir' e 'ihr'"
    )

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = IvoryCanvas
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .imePadding()
                .padding(horizontal = 16.dp)
                .padding(bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_prof_avatar),
                        contentDescription = "Prof. Lukas Weber",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                    )
                    Column {
                        Text(
                            text = "Tutoría con Prof. Lukas (IA)",
                            style = MaterialTheme.typography.titleMedium,
                            color = ObsidianBlack
                        )
                        Text(
                            text = "Pregunta dudas o pide otra explicación",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                IconButton(onClick = onDismiss) {
                    Icon(Icons.Filled.Close, contentDescription = "Cerrar tutoría")
                }
            }

            // Sugerencias rápidas
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                quickPrompts.forEach { prompt ->
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = GoldContainer,
                        border = BorderStroke(1.dp, BrushedGold),
                        modifier = Modifier.clickable(enabled = !isResponding) {
                            onSendQuestion(prompt)
                        }
                    ) {
                        Text(
                            text = prompt,
                            style = MaterialTheme.typography.labelMedium,
                            color = OnGoldContainer,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                        )
                    }
                }
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 200.dp, max = 360.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(messages, key = { it.id }) { msg ->
                    val isProf = msg.isFromProfessor
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = if (isProf) Arrangement.Start else Arrangement.End
                    ) {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = when {
                                msg.isError -> CrimsonSoft
                                isProf -> Color.White
                                else -> ObsidianBlack
                            },
                            border = BorderStroke(
                                1.dp,
                                if (msg.isError) AcademicCrimson else WarmBorder
                            ),
                            modifier = Modifier.fillMaxWidth(0.9f)
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = if (isProf) "Prof. Lukas Weber" else "Tú",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = when {
                                            msg.isError -> AcademicCrimson
                                            isProf -> AcademicCrimson
                                            else -> BrushedGold
                                        }
                                    )
                                    if (isProf && !msg.isStreaming && !msg.isError) {
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                            contentDescription = "Escuchar respuesta",
                                            tint = ObsidianBlack,
                                            modifier = Modifier
                                                .size(20.dp)
                                                .clickable { onSpeakSpanish(msg.text) }
                                        )
                                    }
                                }
                                Text(
                                    text = msg.text,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = if (isProf) ObsidianBlack else Color.White
                                )
                            }
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    placeholder = { Text("Escribe tu duda en español o alemán...") },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("tutor_question_input"),
                    maxLines = 3,
                    enabled = !isResponding
                )
                Surface(
                    shape = CircleShape,
                    color = if (inputText.isNotBlank() && !isResponding) AcademicCrimson else ParchmentSurface,
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("tutor_send_button")
                        .clickable(enabled = inputText.isNotBlank() && !isResponding) {
                            onSendQuestion(inputText)
                            inputText = ""
                        }
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Send,
                            contentDescription = "Enviar pregunta al profesor",
                            tint = if (inputText.isNotBlank() && !isResponding) Color.White else ObsidianBlack
                        )
                    }
                }
            }
        }
    }
}
