package com.fish.tetris.ui.game.screen

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random
import kotlin.system.exitProcess

private val ReloadCyan = Color(0xFF51EEFC)
private val ReloadSea = Color(0xFF6D9AC7)
private val ReloadBgTop = Color(0xFF0C2248)
private val ReloadBgMid = Color(0xFF143A72)
private val ReloadBgBottom = Color(0xFF061428)
private val ReloadInk = Color(0xFF303030)

private val UnselectedMenuLabelBlues = listOf(
    Color(0xFF7EC8FF),
    Color(0xFF6BB8F5),
    Color(0xFF8AD4FF),
    Color(0xFF5AA8EB),
    Color(0xFF9ADCFA),
    Color(0xFF64B0F0),
    Color(0xFF7ABFFF),
)

private data class MenuEntry(
    val label: String,
    val onConfirm: () -> Unit,
)

@Composable
fun MenuScreen(onStart: () -> Unit) {

    val entries = remember(onStart) {
        listOf(
            MenuEntry("NEW GAME", onStart),
            MenuEntry("OPTIONS") { },
            MenuEntry("QUIT") {
                exitProcess(0) },
        )
    }

    val labelBlueByIndex = remember(entries.size) {
        List(entries.size) { UnselectedMenuLabelBlues.random(Random) }
    }

    var selected by remember { mutableIntStateOf(0) }
    val focusRequester = remember { FocusRequester() }

    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }

    val bgBrush = Brush.verticalGradient(
        0f to ReloadBgTop,
        0.42f to ReloadBgMid,
        1f to ReloadBgBottom,
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(bgBrush),
    ) {
        Canvas(Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height

            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(ReloadCyan.copy(alpha = 0.22f), Color.Transparent),
                    center = Offset(w * 0.52f, -h * 0.02f),
                    radius = w * 0.85f,
                ),
                radius = w * 0.85f,
                center = Offset(w * 0.52f, -h * 0.02f),
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(Color.White.copy(alpha = 0.1f), Color.Transparent),
                    center = Offset(w * 0.2f, h * 0.18f),
                    radius = w * 0.35f,
                ),
                radius = w * 0.35f,
                center = Offset(w * 0.2f, h * 0.18f),
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
        ) {
            TetrisTitleBlockReload()
            Spacer(modifier = Modifier.weight(1f))

            Column(
                modifier = Modifier
                    .focusRequester(focusRequester)
                    .focusable()
                    .padding(horizontal = 40.dp, vertical = 36.dp)
                    .onPreviewKeyEvent { event ->
                        if (event.type != KeyEventType.KeyDown) return@onPreviewKeyEvent false
                        when (event.key) {
                            Key.DirectionUp -> {
                                selected = (selected - 1 + entries.size) % entries.size
                                true
                            }
                            Key.DirectionDown -> {
                                selected = (selected + 1) % entries.size
                                true
                            }
                            Key.Enter, Key.NumPadEnter -> {
                                entries[selected].onConfirm()
                                true
                            }
                            else -> false
                        }
                    },
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                entries.forEachIndexed { index, entry ->
                    P3ReloadMenuRow(
                        label = entry.label,
                        selected = index == selected,
                        unselectedLabelColor = labelBlueByIndex[index],
                        onClick = {
                            selected = index
                            entry.onConfirm()
                        },
                    )
                }
            }

            Text(
                text = "↑↓ SELECT   ENTER CONFIRM",
                color = ReloadSea.copy(alpha = 0.9f),
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 2.sp,
                modifier = Modifier.padding(top = 22.dp, start = 12.dp),
            )
        }
    }
}

@Composable
private fun TetrisTitleBlockReload() {
    val titleBrush = Brush.linearGradient(
        colors = listOf(
            Color.White,
            Color(0xFFCDF6FF),
            ReloadCyan.copy(alpha = 0.95f),
        ),
        start = Offset(0f, 0f),
        end = Offset(0f, 96f),
    )
    val titleStyleBase = TextStyle(
        fontSize = 56.sp,
        fontWeight = FontWeight.Black,
        letterSpacing = 10.sp,
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 36.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = "TETRIS",
                style = titleStyleBase.copy(color = ReloadInk.copy(alpha = 0.5f)),
                modifier = Modifier.offset(3.dp, 4.dp),
            )
            Text(
                text = "TETRIS",
                style = titleStyleBase.copy(brush = titleBrush),
            )
        }
        Box(
            modifier = Modifier
                .fillMaxWidth(0.48f)
                .height(1.dp)
                .background(
                    Brush.horizontalGradient(
                        listOf(
                            Color.Transparent,
                            ReloadSea.copy(alpha = 0.5f),
                            ReloadCyan.copy(alpha = 0.85f),
                            Color.White.copy(alpha = 0.35f),
                            ReloadCyan.copy(alpha = 0.65f),
                            Color.Transparent,
                        ),
                    ),
                ),
        )
        Text(
            text = "ARCADE · CLEAR",
            color = ReloadSea,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            letterSpacing = 4.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

@Composable
private fun P3ReloadMenuRow(
    label: String,
    selected: Boolean,
    unselectedLabelColor: Color,
    onClick: () -> Unit,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val shape = RoundedCornerShape(6.dp)

    Box(
        modifier = Modifier
            .fillMaxWidth(0.58f)
            .height(50.dp)
            .clip(shape)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick,
            ),
    ) {
        if (selected) {
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(Color(0xFFFFFFFF)),
            )
        }

        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 18.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (selected) {
                Box(
                    modifier = Modifier
                        .width(3.dp)
                        .fillMaxHeight(0.55f)
                        .background(Color(0xFF111111)),
                )
                Spacer(modifier = Modifier.width(14.dp))
            } else {
                Spacer(modifier = Modifier.width(17.dp))
            }

            Text(
                text = label,
                color = if (selected) Color(0xFF0A0A0A) else unselectedLabelColor,
                fontSize = 17.sp,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.SemiBold,
                letterSpacing = 3.sp,
            )
        }
    }
}
