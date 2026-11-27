package com.example.ui

import android.graphics.Color as AndroidColor
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.FolderShared
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.Medication
import androidx.compose.material.icons.filled.MonitorHeart
import androidx.compose.material.icons.filled.WifiOff
import androidx.compose.material.icons.outlined.FolderShared
import androidx.compose.material.icons.outlined.Medication
import androidx.compose.material.icons.outlined.MonitorHeart
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.components.BiometricsInputCard
import com.example.ui.components.ConstantDiagnosisResultCard
import com.example.ui.components.ConstantsSelectionGrid
import com.example.ui.components.LanguageSelectorDialog
import com.example.ui.components.MedicationsScreen
import com.example.ui.components.PatientRecordsScreen
import com.example.ui.theme.PediaNormTheme

@Composable
fun PediaNormApp(
    viewModel: PediaNormViewModel
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(state.form.saveBannerTimestamp) {
        if (state.form.saveBannerTimestamp != null) {
            snackbarHostState.showSnackbar(state.strings.recordSavedToast)
            viewModel.dismissSaveBanner()
        }
    }

    // Return to primary Constants tab on system Back when on secondary tabs
    BackHandler(enabled = state.form.activeTab != AppTab.CONSTANTS) {
        viewModel.setTab(AppTab.CONSTANTS)
    }

    val context = LocalContext.current
    DisposableEffect(state.isDarkMode) {
        val activity = context as? ComponentActivity
        if (state.isDarkMode) {
            activity?.enableEdgeToEdge(
                statusBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT),
                navigationBarStyle = SystemBarStyle.dark(AndroidColor.TRANSPARENT)
            )
        } else {
            activity?.enableEdgeToEdge(
                statusBarStyle = SystemBarStyle.light(AndroidColor.TRANSPARENT, AndroidColor.TRANSPARENT),
                navigationBarStyle = SystemBarStyle.light(AndroidColor.TRANSPARENT, AndroidColor.TRANSPARENT)
            )
        }
        onDispose {}
    }

    val layoutDirection = if (state.language.isRtl) LayoutDirection.Rtl else LayoutDirection.Ltr

    CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
        PediaNormTheme(
            darkTheme = state.isDarkMode,
            isArabic = state.language.isRtl
        ) {
            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val useNavigationRail = maxWidth >= 600.dp
                val useTwoPaneConstants = maxWidth >= 840.dp

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = MaterialTheme.colorScheme.background,
                    snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
                    topBar = {
                        PediaTopBar(
                            state = state,
                            onToggleDarkMode = viewModel::toggleDarkMode,
                            onLanguageClick = { viewModel.setLanguageDialogVisible(true) }
                        )
                    },
                    bottomBar = {
                        if (!useNavigationRail) {
                            PediaBottomNavBar(
                                activeTab = state.form.activeTab,
                                state = state,
                                onSelectTab = viewModel::setTab
                            )
                        }
                    }
                ) { innerPadding ->
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        if (useNavigationRail) {
                            PediaNavRail(
                                activeTab = state.form.activeTab,
                                state = state,
                                onSelectTab = viewModel::setTab
                            )
                        }

                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                        ) {
                            when (state.form.activeTab) {
                                AppTab.CONSTANTS -> {
                                    ConstantsWorkbenchContent(
                                        state = state,
                                        viewModel = viewModel,
                                        twoPane = useTwoPaneConstants
                                    )
                                }
                                AppTab.MEDICATIONS -> {
                                    MedicationsScreen(
                                        biometrics = state.biometrics,
                                        computedAge = state.computedAge,
                                        drugs = state.drugCalculations,
                                        searchQuery = state.form.medSearchQuery,
                                        selectedCategory = state.form.selectedDrugCategory,
                                        highDoseMode = state.form.highDoseMode,
                                        strings = state.strings,
                                        onSearchChange = viewModel::updateMedSearch,
                                        onSelectCategory = viewModel::selectDrugCategory,
                                        onToggleHighDose = viewModel::toggleHighDoseMode,
                                        onGoToBiometrics = { viewModel.setTab(AppTab.CONSTANTS) }
                                    )
                                }
                                AppTab.RECORDS -> {
                                    PatientRecordsScreen(
                                        records = state.filteredRecords,
                                        searchQuery = state.form.recordSearchQuery,
                                        strings = state.strings,
                                        onSearchChange = viewModel::updateRecordSearch,
                                        onLoadRecord = viewModel::loadRecord,
                                        onDeleteRecord = viewModel::deleteRecord
                                    )
                                }
                            }
                        }
                    }
                }

                if (state.form.showLanguageDialog) {
                    LanguageSelectorDialog(
                        currentLanguage = state.language,
                        strings = state.strings,
                        onSelectLanguage = viewModel::selectLanguage,
                        onDismiss = { viewModel.setLanguageDialogVisible(false) }
                    )
                }
            }
        }
    }
}

@Composable
private fun ConstantsWorkbenchContent(
    state: PediaNormUiState,
    viewModel: PediaNormViewModel,
    twoPane: Boolean
) {
    if (twoPane) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Column(
                modifier = Modifier
                    .weight(0.44f)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                BiometricsInputCard(
                    form = state.form,
                    computedAge = state.computedAge,
                    hasRequiredCoreData = state.biometrics.hasRequiredCoreData,
                    strings = state.strings,
                    onNameChange = viewModel::updatePatientName,
                    onSexChange = viewModel::updateSex,
                    onWeightChange = viewModel::updateWeight,
                    onHeightChange = viewModel::updateHeight,
                    onBirthDateChange = viewModel::updateBirthDate,
                    onQuickAgePreset = viewModel::applyQuickAgePreset,
                    onSavePatient = viewModel::saveCurrentPatient,
                    onClearForm = viewModel::clearForm
                )
                ClinicalDisclaimerFooter(state.strings.clinicalDisclaimer)
            }

            Column(
                modifier = Modifier
                    .weight(0.56f)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                ConstantsSelectionGrid(
                    selectedConstant = state.form.selectedConstant,
                    hasRequiredCoreData = state.biometrics.hasRequiredCoreData,
                    strings = state.strings,
                    onSelectConstant = viewModel::selectConstant
                )
                ConstantDiagnosisResultCard(
                    result = state.activeConstantResult,
                    hasRequiredCoreData = state.biometrics.hasRequiredCoreData,
                    selectedConstant = state.form.selectedConstant,
                    form = state.form,
                    strings = state.strings,
                    onMeasuredHrChange = viewModel::updateMeasuredHr,
                    onMeasuredRrChange = viewModel::updateMeasuredRr,
                    onMeasuredSbpChange = viewModel::updateMeasuredSbp,
                    onMeasuredDbpChange = viewModel::updateMeasuredDbp,
                    onMeasuredTempChange = viewModel::updateMeasuredTemp,
                    onMeasuredSpo2Change = viewModel::updateMeasuredSpo2,
                    onCreatinineChange = viewModel::updateSerumCreatinine,
                    onClearMeasured = viewModel::clearMeasuredForConstant
                )
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            BiometricsInputCard(
                form = state.form,
                computedAge = state.computedAge,
                hasRequiredCoreData = state.biometrics.hasRequiredCoreData,
                strings = state.strings,
                onNameChange = viewModel::updatePatientName,
                onSexChange = viewModel::updateSex,
                onWeightChange = viewModel::updateWeight,
                onHeightChange = viewModel::updateHeight,
                onBirthDateChange = viewModel::updateBirthDate,
                onQuickAgePreset = viewModel::applyQuickAgePreset,
                onSavePatient = viewModel::saveCurrentPatient,
                onClearForm = viewModel::clearForm
            )

            ConstantsSelectionGrid(
                selectedConstant = state.form.selectedConstant,
                hasRequiredCoreData = state.biometrics.hasRequiredCoreData,
                strings = state.strings,
                onSelectConstant = viewModel::selectConstant
            )

            ConstantDiagnosisResultCard(
                result = state.activeConstantResult,
                hasRequiredCoreData = state.biometrics.hasRequiredCoreData,
                selectedConstant = state.form.selectedConstant,
                form = state.form,
                strings = state.strings,
                onMeasuredHrChange = viewModel::updateMeasuredHr,
                onMeasuredRrChange = viewModel::updateMeasuredRr,
                onMeasuredSbpChange = viewModel::updateMeasuredSbp,
                onMeasuredDbpChange = viewModel::updateMeasuredDbp,
                onMeasuredTempChange = viewModel::updateMeasuredTemp,
                onMeasuredSpo2Change = viewModel::updateMeasuredSpo2,
                onCreatinineChange = viewModel::updateSerumCreatinine,
                onClearMeasured = viewModel::clearMeasuredForConstant
            )

            ClinicalDisclaimerFooter(state.strings.clinicalDisclaimer)
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun PediaTopBar(
    state: PediaNormUiState,
    onToggleDarkMode: () -> Unit,
    onLanguageClick: () -> Unit
) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 1.dp,
        shadowElevation = 2.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.primary),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.MedicalServices,
                        contentDescription = state.strings.appTitle,
                        tint = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.size(22.dp)
                    )
                }
                Column {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = state.strings.appTitle,
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(3.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.WifiOff,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(11.dp)
                                )
                                Text(
                                    text = state.strings.offlineBadge,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                    Text(
                        text = state.strings.appSubtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.primaryContainer,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .clickable(onClick = onToggleDarkMode)
                        .testTag("theme_toggle_button")
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = if (state.isDarkMode) Icons.Filled.LightMode else Icons.Filled.DarkMode,
                            contentDescription = state.strings.toggleThemeDesc,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.primaryContainer,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary),
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .clip(RoundedCornerShape(50))
                        .clickable(onClick = onLanguageClick)
                        .testTag("language_selector_button")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Language,
                            contentDescription = state.strings.languageDialogTitle,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = state.language.shortCode,
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun PediaBottomNavBar(
    activeTab: AppTab,
    state: PediaNormUiState,
    onSelectTab: (AppTab) -> Unit
) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        tonalElevation = 4.dp,
        windowInsets = WindowInsets.navigationBars
    ) {
        NavigationBarItem(
            selected = activeTab == AppTab.CONSTANTS,
            onClick = { onSelectTab(AppTab.CONSTANTS) },
            icon = {
                Icon(
                    imageVector = if (activeTab == AppTab.CONSTANTS) Icons.Filled.MonitorHeart else Icons.Outlined.MonitorHeart,
                    contentDescription = state.strings.navConstants
                )
            },
            label = { Text(state.strings.navConstants, maxLines = 1) },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = MaterialTheme.colorScheme.primary,
                selectedTextColor = MaterialTheme.colorScheme.primary,
                indicatorColor = MaterialTheme.colorScheme.primaryContainer
            ),
            modifier = Modifier.testTag("nav_tab_constants")
        )
        NavigationBarItem(
            selected = activeTab == AppTab.MEDICATIONS,
            onClick = { onSelectTab(AppTab.MEDICATIONS) },
            icon = {
                Icon(
                    imageVector = if (activeTab == AppTab.MEDICATIONS) Icons.Filled.Medication else Icons.Outlined.Medication,
                    contentDescription = state.strings.navMedications
                )
            },
            label = { Text(state.strings.navMedications, maxLines = 1) },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = MaterialTheme.colorScheme.primary,
                selectedTextColor = MaterialTheme.colorScheme.primary,
                indicatorColor = MaterialTheme.colorScheme.primaryContainer
            ),
            modifier = Modifier.testTag("nav_tab_medications")
        )
        NavigationBarItem(
            selected = activeTab == AppTab.RECORDS,
            onClick = { onSelectTab(AppTab.RECORDS) },
            icon = {
                Icon(
                    imageVector = if (activeTab == AppTab.RECORDS) Icons.Filled.FolderShared else Icons.Outlined.FolderShared,
                    contentDescription = state.strings.navRecords
                )
            },
            label = { Text("${state.strings.navRecords} (${state.savedRecords.size})", maxLines = 1) },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = MaterialTheme.colorScheme.primary,
                selectedTextColor = MaterialTheme.colorScheme.primary,
                indicatorColor = MaterialTheme.colorScheme.primaryContainer
            ),
            modifier = Modifier.testTag("nav_tab_records")
        )
    }
}

@Composable
private fun PediaNavRail(
    activeTab: AppTab,
    state: PediaNormUiState,
    onSelectTab: (AppTab) -> Unit
) {
    NavigationRail(
        containerColor = MaterialTheme.colorScheme.surface,
        modifier = Modifier
            .fillMaxHeight()
            .windowInsetsPadding(WindowInsets.navigationBars)
    ) {
        Spacer(modifier = Modifier.height(12.dp))
        NavigationRailItem(
            selected = activeTab == AppTab.CONSTANTS,
            onClick = { onSelectTab(AppTab.CONSTANTS) },
            icon = {
                Icon(
                    imageVector = if (activeTab == AppTab.CONSTANTS) Icons.Filled.MonitorHeart else Icons.Outlined.MonitorHeart,
                    contentDescription = state.strings.navConstants
                )
            },
            label = { Text(state.strings.navConstants) },
            colors = NavigationRailItemDefaults.colors(
                selectedIconColor = MaterialTheme.colorScheme.primary,
                selectedTextColor = MaterialTheme.colorScheme.primary,
                indicatorColor = MaterialTheme.colorScheme.primaryContainer
            )
        )
        NavigationRailItem(
            selected = activeTab == AppTab.MEDICATIONS,
            onClick = { onSelectTab(AppTab.MEDICATIONS) },
            icon = {
                Icon(
                    imageVector = if (activeTab == AppTab.MEDICATIONS) Icons.Filled.Medication else Icons.Outlined.Medication,
                    contentDescription = state.strings.navMedications
                )
            },
            label = { Text(state.strings.navMedications) },
            colors = NavigationRailItemDefaults.colors(
                selectedIconColor = MaterialTheme.colorScheme.primary,
                selectedTextColor = MaterialTheme.colorScheme.primary,
                indicatorColor = MaterialTheme.colorScheme.primaryContainer
            )
        )
        NavigationRailItem(
            selected = activeTab == AppTab.RECORDS,
            onClick = { onSelectTab(AppTab.RECORDS) },
            icon = {
                Icon(
                    imageVector = if (activeTab == AppTab.RECORDS) Icons.Filled.FolderShared else Icons.Outlined.FolderShared,
                    contentDescription = state.strings.navRecords
                )
            },
            label = { Text("${state.strings.navRecords} (${state.savedRecords.size})") },
            colors = NavigationRailItemDefaults.colors(
                selectedIconColor = MaterialTheme.colorScheme.primary,
                selectedTextColor = MaterialTheme.colorScheme.primary,
                indicatorColor = MaterialTheme.colorScheme.primaryContainer
            )
        )
    }
}

@Composable
private fun ClinicalDisclaimerFooter(text: String) {
    Surface(
        shape = MaterialTheme.shapes.small,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(12.dp)
        )
    }
}
