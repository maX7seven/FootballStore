package ru.footballstore

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import dagger.hilt.android.AndroidEntryPoint
import ru.footballstore.presentation.FootballStoreRoot
import ru.footballstore.presentation.theme.FootballStoreTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { FootballStoreTheme { FootballStoreRoot() } }
    }
}
