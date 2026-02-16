package com.hydrosmart.ai.ui.screens

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.AttachFile
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.SmartToy
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.hydrosmart.ai.data.ChatMessage
import com.hydrosmart.ai.ui.HydroBackground
import com.hydrosmart.ai.ui.theme.*
import com.hydrosmart.ai.viewmodel.MainViewModel

@Composable
fun AiChatScreen(viewModel: MainViewModel) {
    var text by remember { mutableStateOf("") }
    val messages by viewModel.chatMessages.collectAsState()
    val reversedMessages = remember(messages) { messages.reversed() }

    // PERBAIKAN: Variable apiKey dihapus karena sudah ada di ViewModel
    val suggestions = listOf("Analisa Arus", "Efisiensi", "Status Filter", "Cek Tegangan")

    val density = LocalDensity.current
    val isKeyboardOpen = WindowInsets.ime.getBottom(density) > 0

    val inputBottomPadding by animateDpAsState(
        targetValue = if (isKeyboardOpen) 0.dp else 110.dp,
        label = "InputPosition"
    )

    val listContentPadding by animateDpAsState(
        targetValue = if (isKeyboardOpen) 90.dp else 240.dp,
        label = "ListPadding"
    )

    val listState = rememberLazyListState()

    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(0)
        }
    }

    HydroBackground {
        Box(
            modifier = Modifier.fillMaxSize()
        ) {

            // --- 1. LIST CHAT ---
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp),
                reverseLayout = true,
                contentPadding = PaddingValues(top = 130.dp, bottom = listContentPadding),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(reversedMessages) { msg -> ChatBubble(msg) }
                item {
                    if (messages.isEmpty()) {
                        ChatBubble(ChatMessage("model", "Halo! Saya siap membantu monitoring alat Anda."))
                    }
                }
            }

            // --- 2. HEADER ---
            Surface(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .fillMaxWidth(),
                shape = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp),
                color = SoftBlue,
                shadowElevation = 10.dp
            ) {
                Row(
                    modifier = Modifier
                        .statusBarsPadding()
                        .padding(horizontal = 24.dp, vertical = 20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = CircleShape,
                        color = PureWhite.copy(alpha = 0.2f),
                        modifier = Modifier.size(48.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Default.SmartToy, null, tint = PureWhite, modifier = Modifier.size(26.dp))
                        }
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            "Smydra Assistant",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            color = PureWhite
                        )
                        Text(
                            "Online • Gemini 1.5",
                            style = MaterialTheme.typography.bodyMedium,
                            color = PureWhite.copy(alpha = 0.9f)
                        )
                    }
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.MoreVert, null, tint = PureWhite)
                    }
                }
            }

            // --- 3. INPUT AREA ---
            Column(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .imePadding()
                    .padding(bottom = inputBottomPadding)
            ) {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 24.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.padding(bottom = 12.dp)
                ) {
                    items(suggestions) { label ->
                        // PERBAIKAN: Hanya mengirim 'label', tidak ada API Key
                        SuggestionPill(label) { viewModel.sendAiPrompt(label) }
                    }
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp)
                        .padding(bottom = 16.dp)
                ) {
                    InputBarUi(
                        text,
                        { text = it },
                        // PERBAIKAN: Hanya mengirim 'text', tidak ada API Key
                        { if (text.isNotBlank()) { viewModel.sendAiPrompt(text); text = "" } }
                    )
                }
            }
        }
    }
}

// --- UI COMPONENTS ---

@Composable
fun ChatBubble(msg: ChatMessage) {
    val isUser = msg.role == "user"
    val align = if (isUser) Alignment.CenterEnd else Alignment.CenterStart
    val bg = if (isUser) SoftBlue else PureWhite
    val textColor = if (isUser) PureWhite else DarkText

    val shape = if (isUser)
        RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp, bottomStart = 24.dp, bottomEnd = 4.dp)
    else
        RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp, bottomStart = 4.dp, bottomEnd = 24.dp)

    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = align) {
        Surface(
            color = bg,
            shape = shape,
            shadowElevation = if(isUser) 4.dp else 2.dp,
            modifier = Modifier.widthIn(max = 280.dp)
        ) {
            Text(
                text = msg.content,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                color = textColor,
                style = MaterialTheme.typography.bodyMedium.copy(lineHeight = 22.sp)
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InputBarUi(text: String, onTextChange: (String) -> Unit, onSend: () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = CircleShape,
        color = PureWhite,
        shadowElevation = 8.dp
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(4.dp)
        ) {
            IconButton(onClick = {}) {
                Icon(Icons.Default.AttachFile, null, tint = SoftGray.copy(0.7f), modifier = Modifier.size(20.dp))
            }

            TextField(
                value = text,
                onValueChange = onTextChange,
                placeholder = { Text("Ketik pesan...", color = SoftGray.copy(0.7f), fontSize = 14.sp) },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    cursorColor = SoftBlue
                ),
                modifier = Modifier.weight(1f),
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                keyboardActions = KeyboardActions(onSend = { onSend() }),
                textStyle = LocalTextStyle.current.copy(fontSize = 14.sp, color = DarkText)
            )

            Surface(
                onClick = onSend,
                shape = CircleShape,
                color = SoftBlue,
                modifier = Modifier.size(40.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        Icons.AutoMirrored.Filled.Send,
                        null,
                        tint = PureWhite,
                        modifier = Modifier.size(18.dp).offset(x = (-1).dp)
                    )
                }
            }
        }
    }
}

@Composable
fun SuggestionPill(text: String, onClick: () -> Unit) {
    Surface(
        shape = CircleShape,
        color = PureWhite.copy(alpha = 0.9f),
        border = androidx.compose.foundation.BorderStroke(1.dp, SoftBlue.copy(alpha = 0.2f)),
        shadowElevation = 2.dp,
        modifier = Modifier
            .clip(CircleShape)
            .clickable(onClick = onClick)
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            color = SoftBlue,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium
        )
    }
}