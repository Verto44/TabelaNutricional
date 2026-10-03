package com.zenkailabs.tabelanutricional.ui.component

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LocalContentColor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.zenkailabs.tabelanutricional.R
import com.zenkailabs.tabelanutricional.ui.theme.Background
import com.zenkailabs.tabelanutricional.ui.theme.Secondary
import com.zenkailabs.tabelanutricional.ui.theme.TabelaNutricionalTheme
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun LoveButton(modifier: Modifier = Modifier, onClick: (isSelected: Boolean) -> Unit) {
    var isSelected by remember { mutableStateOf(false) }
    var isPressed by remember { mutableStateOf(false) }

    LaunchedEffect(key1 = isPressed) {
        if (isPressed) {
            delay(300.milliseconds)
            isPressed = false
        }
    }

    val color by animateColorAsState(
        targetValue = if (isSelected) Secondary else LocalContentColor.current,
        animationSpec = tween(durationMillis = 300)
    )

    val scale by animateFloatAsState(
        targetValue = if (isPressed) 1.2f else 1.0f,
        animationSpec = tween(durationMillis = 300)
    )

    IconButton(
        modifier = modifier,
        colors = IconButtonDefaults.iconButtonColors(
            containerColor = Background,
            contentColor = color
        ),
        onClick = {
            isPressed = true
            isSelected = !isSelected
            onClick(isSelected)
        }
    ) {
        Icon(
            modifier = Modifier.scale(scale),
            painter = painterResource(id = if (isSelected) R.drawable.ic_heart_filled else R.drawable.ic_heart),
            contentDescription = stringResource(id = R.string.botao_coracao)
        )
    }
}

@Preview(name = "Love button")
@Composable
private fun LoveButtonPreview() {
    TabelaNutricionalTheme {
        Box(
            modifier = Modifier.size(80.dp),
            contentAlignment = Alignment.Center
        ) {
            LoveButton(
                modifier = Modifier.size(48.dp),
                onClick = {}
            )
        }
    }
}
