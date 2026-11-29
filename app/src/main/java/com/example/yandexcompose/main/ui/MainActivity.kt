package com.example.yandexcompose.main.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.yandexcompose.R
import com.example.yandexcompose.core.domain.model.Contact
import com.example.yandexcompose.features.detail.ui.ContactDetailsScreen
import com.example.yandexcompose.ui.theme.YandexComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            YandexComposeTheme {
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//
//                    )
            }
        }
    }
}

@Composable
@Preview(showSystemUi = true, name = "correct data")
fun ContactDetailsScreenPreview() {
    YandexComposeTheme {
        ContactDetailsScreen(
            contact = Contact(
                name = "Евгений",
                surname = "Андреевич",
                familyName = "Лукашин",
                imageRes = null,
                isFavorite = true,
                phone = "+7 904 436 72 01",
                address = "г. Москва, 3-я улица Строителей, д. 25, кв. 12",
                email = "Elkashin@practicum.ru",
            )
        )
    }
}

@Composable
@Preview(showSystemUi = true, name = "lack favorite and email and surname")
fun ContactDetailsScreenLackPreview() {
    YandexComposeTheme {
        ContactDetailsScreen(
            contact = Contact(
                name = "Василий",
                familyName = "Кузякин",
                imageRes = R.drawable.rast,
                isFavorite = false,
                phone = "",
                address = "Ивановская область, дер. Крутово, д. 4",
            )
        )
    }
}