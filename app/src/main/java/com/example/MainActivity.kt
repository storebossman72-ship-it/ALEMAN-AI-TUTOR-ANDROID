package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Route
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.Book
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Route
import androidx.compose.material.icons.outlined.School
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.core.configureAppCheck
import com.example.ui.AcademyViewModel
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LearningPathScreen
import com.example.ui.screens.SmartNotebookScreen
import com.example.ui.screens.StudentProgressScreen
import com.example.ui.screens.VirtualClassroomScreen
import com.example.ui.theme.AcademicCrimson
import com.example.ui.theme.BrushedGold
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.AlemanTutorTheme

enum class AcademyRoute(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    INICIO("inicio", "Inicio", Icons.Filled.Home, Icons.Outlined.Home),
    RUTA("ruta", "Ruta", Icons.Filled.Route, Icons.Outlined.Route),
    AULA("aula", "Aula", Icons.Filled.School, Icons.Outlined.School),
    CUADERNO("cuaderno", "Cuaderno", Icons.Filled.Book, Icons.Outlined.Book),
    PROGRESO("progreso", "Progreso", Icons.Filled.BarChart, Icons.Outlined.BarChart)
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // App Check MUST be configured with launch intent before any UI, ViewModel, or Firebase AI call
        configureAppCheck(this, intent)

        enableEdgeToEdge()
        setContent {
            AlemanTutorTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AlemanAcademyApp()
                }
            }
        }
    }
}

@Composable
fun AlemanAcademyApp(viewModel: AcademyViewModel = viewModel()) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: AcademyRoute.INICIO.route

    val classroomState by viewModel.classroomState.collectAsStateWithLifecycle()
    val voiceState by viewModel.voiceState.collectAsStateWithLifecycle()
    val notebookEntries by viewModel.notebookEntries.collectAsStateWithLifecycle()
    val progressState by viewModel.progressState.collectAsStateWithLifecycle()

    fun navigateTo(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 700.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            bottomBar = {
                if (!useRail) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface,
                        tonalElevation = 4.dp
                    ) {
                        AcademyRoute.entries.forEach { dest ->
                            val selected = currentRoute == dest.route
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateTo(dest.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = dest.label
                                    )
                                },
                                label = { Text(dest.label, maxLines = 1) },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = ObsidianBlack,
                                    selectedTextColor = AcademicCrimson,
                                    indicatorColor = GoldContainer
                                ),
                                modifier = Modifier.testTag("nav_${dest.route}")
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        AcademyRoute.entries.forEach { dest ->
                            val selected = currentRoute == dest.route
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateTo(dest.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = dest.label
                                    )
                                },
                                label = { Text(dest.label) }
                            )
                        }
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = AcademyRoute.INICIO.route,
                    modifier = Modifier.weight(1f)
                ) {
                    composable(AcademyRoute.INICIO.route) {
                        HomeScreen(
                            progressState = progressState,
                            onEnterClassroom = { navigateTo(AcademyRoute.AULA.route) },
                            onOpenRoadmap = { navigateTo(AcademyRoute.RUTA.route) },
                            onOpenNotebook = { navigateTo(AcademyRoute.CUADERNO.route) },
                            onOpenProgress = { navigateTo(AcademyRoute.PROGRESO.route) }
                        )
                    }
                    composable(AcademyRoute.RUTA.route) {
                        LearningPathScreen(
                            progressState = progressState,
                            onOpenModulo0 = { navigateTo(AcademyRoute.AULA.route) }
                        )
                    }
                    composable(AcademyRoute.AULA.route) {
                        VirtualClassroomScreen(
                            classroomState = classroomState,
                            voiceState = voiceState,
                            progressState = progressState,
                            onPhaseSelected = viewModel::selectPhase,
                            onCompletePhaseAndAdvance = viewModel::markCurrentPhaseCompleted,
                            onPronounSelected = viewModel::selectPronoun,
                            onSpeakGerman = viewModel::speakGerman,
                            onSpeakSpanish = viewModel::speakSpanish,
                            onRepeatAudio = viewModel::repeatAudio,
                            onPauseAudio = viewModel::pauseOrStopAudio,
                            onSpeedSelected = viewModel::setSpeechRate,
                            onToggleTranslations = viewModel::toggleTranslations,
                            onToggleSubtitles = viewModel::toggleSubtitles,
                            onToggleDiscovery = viewModel::toggleDiscoveryCard,
                            onSubmitExercise = viewModel::submitExerciseAnswer,
                            onSubmitAlternative = viewModel::submitAlternativePractice,
                            onSaveToNotebook = viewModel::saveToNotebook,
                            onSetTutorOpen = viewModel::setTutorOpen,
                            onAskProfessor = viewModel::askVirtualProfessor,
                            onShowOnChalkboard = viewModel::showOnChalkboardAndSpeak
                        )
                    }
                    composable(AcademyRoute.CUADERNO.route) {
                        SmartNotebookScreen(
                            entries = notebookEntries,
                            onSpeakGerman = viewModel::speakGerman,
                            onAddNote = viewModel::saveToNotebook,
                            onDeleteNote = viewModel::deleteNotebookEntry
                        )
                    }
                    composable(AcademyRoute.PROGRESO.route) {
                        StudentProgressScreen(
                            progressState = progressState,
                            onGoToClassroom = { navigateTo(AcademyRoute.AULA.route) },
                            onResetProgress = viewModel::resetDemoProgress
                        )
                    }
                }
            }
        }
    }
}
