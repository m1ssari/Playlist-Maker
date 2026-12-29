
package com.practicum.practicumtestapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.practicum.practicumtestapp.ui.theme.MyApplicationTheme

private val Blue = Color(0xFF3775E8)
private val Black = Color(0xFF1A1B22)
private val Gray = Color(0xFFAEAEAE)

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MyApplicationTheme {
                MainScreen(
                    onSearchClick = {
                        startActivity(
                            Intent(this, SearchActivity::class.java)
                        )
                    },
                    onPlaylistsClick = {
                        Toast.makeText(
                            this,
                            "Нажата кнопка \"Плейлисты\"",
                            Toast.LENGTH_SHORT
                        ).show()
                    },
                    onFavoritesClick = {
                        Toast.makeText(
                            this,
                            "Нажата кнопка \"Избранное\"",
                            Toast.LENGTH_SHORT
                        ).show()
                    },
                    onSettingsClick = {
                        startActivity(
                            Intent(this, SettingsActivity::class.java)
                        )
                    }
                )
            }
        }
    }
}

@Composable
fun MainScreen(
    onSearchClick: () -> Unit,
    onPlaylistsClick: () -> Unit,
    onFavoritesClick: () -> Unit,
    onSettingsClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Blue)
    ) {
        // Синяя шапка
        Text(
            text = "Playlist Maker",
            color = Color.White,
            fontSize = 20.sp,
            modifier = Modifier
                .fillMaxWidth()
                .height(72.dp)
                .padding(start = 16.dp, top = 12.dp)
        )

        Surface(
            modifier = Modifier
                .fillMaxSize(),
            color = Color.White,
            shape = RoundedCornerShape(
                topStart = 16.dp,
                topEnd = 16.dp
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 8.dp)
            ) {
                MainMenuItem(
                    icon = "⌕",
                    title = "Поиск",
                    onClick = onSearchClick
                )

                MainMenuItem(
                    icon = "▣",
                    title = "Плейлисты",
                    onClick = onPlaylistsClick
                )

                MainMenuItem(
                    icon = "♡",
                    title = "Избранное",
                    onClick = onFavoritesClick
                )

                MainMenuItem(
                    icon = "⚙",
                    title = "Настройки",
                    onClick = onSettingsClick
                )
            }
        }
    }
}

@Composable
fun MainMenuItem(
    icon: String,
    title: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(54.dp)
            .clickable { onClick() }
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = icon,
            fontSize = 24.sp,
            color = Black
        )

        Spacer(modifier = Modifier.width(12.dp))

        Text(
            text = title,
            fontSize = 18.sp,
            color = Black,
            modifier = Modifier.weight(1f)
        )

        Text(
            text = "›",
            fontSize = 28.sp,
            color = Gray
        )
    }
}