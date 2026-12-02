package com.example.yandexcompose.features.detail.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.yandexcompose.R

@Composable
fun ContactAvatar(
    @DrawableRes id: Int?,
    name: String,
    familyName: String,
    modifier: Modifier = Modifier
) {
    val firstChars = remember {
        "${name.take(1)}${familyName.take(1)}"
    }

    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        if (id != null) {
            Image(
                modifier = Modifier.height(60.dp),
                painter = painterResource(id),
                contentDescription = stringResource(R.string.detail_description_avatar)
            )
        } else {
            Icon(
                painter = painterResource(R.drawable.circle),
                contentDescription = stringResource(R.string.detail_description_avatar),
                tint = Color.LightGray
            )
            Text(
                text = firstChars,
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}