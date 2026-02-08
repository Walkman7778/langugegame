package com.example.languagegame.presentation.ui.screens.language


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.languagegame.presentation.ui.components.buttons.LanguageButton
import com.example.languagegame.presentation.ui.components.buttons.PrimaryButton
import com.example.languagegame.presentation.ui.navigation.Screen
import com.example.languagegame.presentation.ui.theme.Typography
import com.example.languagegame.presentation.viewmodel.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LanguageSelectionScreen(
    navController: NavController,
    viewModel: MainViewModel = hiltViewModel(),
    modifier: Modifier = Modifier
) {
    val languages = remember {
        listOf(
            Language("en", "English", "English", "🇬🇧", true, 100),
            Language("es", "Spanish", "Español", "🇪🇸", true, 80),
            Language("fr", "French", "Français", "🇫🇷", true, 75),
            Language("de", "German", "Deutsch", "🇩🇪", true, 70),
            Language("ru", "Russian", "Русский", "🇷🇺", true, 90),
            Language("zh", "Chinese", "中文", "🇨🇳", true, 60),
            Language("ja", "Japanese", "日本語", "🇯🇵", true, 65),
            Language("it", "Italian", "Italiano", "🇮🇹", true, 70),
            Language("pt", "Portuguese", "Português", "🇵🇹", true, 68),
            Language("ko", "Korean", "한국어", "🇰🇷", true, 55)
        )
    }

    var selectedLanguage by remember { mutableStateOf<String?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Выберите язык",
                        style = Typography.headlineSmall,
                        fontWeight = FontWeight.SemiBold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Назад"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Text(
                text = "Выберите язык, который хотите изучать:",
                style = Typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f),
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(languages) { language ->
                    LanguageButton(
                        languageCode = language.code,
                        languageName = language.name,
                        flagEmoji = language.flagEmoji,
                        isSelected = selectedLanguage == language.code,
                        onClick = {
                            selectedLanguage = language.code
                        }
                    )
                }
            }

            PrimaryButton(
                text = "Продолжить",
                onClick = {
                    selectedLanguage?.let { language ->
                        navController.navigate(
                            Screen.Difficulty.createRoute(language)
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = selectedLanguage != null
            )
        }
    }
}