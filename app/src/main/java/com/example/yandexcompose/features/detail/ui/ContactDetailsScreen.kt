package com.example.yandexcompose.features.detail.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.yandexcompose.R
import com.example.yandexcompose.core.domain.model.Contact
import com.example.yandexcompose.features.detail.ui.components.ContactAvatar
import com.example.yandexcompose.features.detail.ui.components.ContactInfoItem

@Composable
fun ContactDetailsScreen(modifier: Modifier = Modifier, contact: Contact) {

    val fullName = remember(contact) {
        if (contact.surname != null) "${contact.name} ${contact.surname}" else contact.name
    }

    Column(
        modifier = modifier
            .padding(20.dp)
            .fillMaxSize(),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            ContactAvatar(
                id = contact.imageRes,
                name = contact.name,
                familyName = contact.familyName,
                modifier = Modifier.padding(bottom = 12.dp)
            )
            Text(text = fullName, style = MaterialTheme.typography.titleMedium)
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    modifier = Modifier.padding(end = 5.dp),
                    text = contact.familyName,
                    style = MaterialTheme.typography.titleLarge
                )
                if (contact.isFavorite)
                    Image(
                        painter = painterResource(android.R.drawable.btn_star_big_on),
                        contentDescription = null,
                    )
            }
        }
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            ContactInfoItem(
                label = stringResource(R.string.phone),
                value = contact.phone.ifBlank { "---" }
            )
            ContactInfoItem(
                label = stringResource(R.string.address),
                value = contact.address
            )
            contact.email?.let { email ->
                ContactInfoItem(
                    label = stringResource(R.string.email),
                    value = email
                )
            }
        }
    }
}