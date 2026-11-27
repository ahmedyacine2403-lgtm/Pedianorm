package com.example.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.Assessment
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocalDrink
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.MonitorHeart
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.SquareFoot
import androidx.compose.material.icons.filled.Thermostat
import androidx.compose.material.icons.filled.TouchApp
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.domain.model.ClinicalSeverity
import com.example.domain.model.ConstantCalculationResult
import com.example.domain.model.VitalConstantType
import com.example.localization.AppStrings
import com.example.ui.FormInputState
import com.example.ui.theme.SeverityCautionBg
import com.example.ui.theme.SeverityCautionBorder
import com.example.ui.theme.SeverityCautionText
import com.example.ui.theme.SeverityCriticalBg
import com.example.ui.theme.SeverityCriticalBorder
import com.example.ui.theme.SeverityCriticalText
import com.example.ui.theme.SeverityInfoBg
import com.example.ui.theme.SeverityInfoBorder
import com.example.ui.theme.SeverityInfoText
import com.example.ui.theme.SeverityNormalBg
import com.example.ui.theme.SeverityNormalBorder
import com.example.ui.theme.SeverityNormalText

@Composable
fun ConstantsSelectionGrid(
    selectedConstant: VitalConstantType?,
    hasRequiredCoreData: Boolean,
    strings: AppStrings,
    onSelectConstant: (VitalConstantType) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(
                text = strings.selectConstantTitle,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = strings.selectConstantSubtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
            val columns = when {
                maxWidth >= 700.dp -> 3
                else -> 2
            }
            val rows = VitalConstantType.entries.chunked(columns)

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                rows.forEach { rowItems ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        rowItems.forEach { constantType ->
                            val isSelected = selectedConstant == constantType
                            ConstantSelectorTile(
                                type = constantType,
                                title = strings.constantNames[constantType].orEmpty(),
                                subtitle = strings.constantShortDesc[constantType].orEmpty(),
                                icon = iconForConstant(constantType),
                                isSelected = isSelected,
                                enabled = hasRequiredCoreData,
                                onClick = { onSelectConstant(constantType) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                        repeat(columns - rowItems.size) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ConstantSelectorTile(
    type: VitalConstantType,
    title: String,
    subtitle: String,
    icon: ImageVector,
    isSelected: Boolean,
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val containerColor = when {
        isSelected -> MaterialTheme.colorScheme.primary
        enabled -> MaterialTheme.colorScheme.surface
        else -> MaterialTheme.colorScheme.surfaceContainerLow
    }
    val contentColor = when {
        isSelected -> MaterialTheme.colorScheme.onPrimary
        enabled -> MaterialTheme.colorScheme.onSurface
        else -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
    }
    val borderColor = when {
        isSelected -> MaterialTheme.colorScheme.primary
        enabled -> MaterialTheme.colorScheme.outlineVariant
        else -> MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
    }

    Surface(
        modifier = modifier
            .heightIn(min = 84.dp)
            .clip(MaterialTheme.shapes.medium)
            .clickable(onClick = onClick)
            .testTag("constant_tile_${type.name.lowercase()}"),
        shape = MaterialTheme.shapes.medium,
        color = containerColor,
        tonalElevation = if (isSelected) 4.dp else 1.dp,
        border = BorderStroke(if (isSelected) 1.5.dp else 1.dp, borderColor)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(
                        if (isSelected) MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.18f)
                        else MaterialTheme.colorScheme.primaryContainer
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = if (isSelected) MaterialTheme.colorScheme.onPrimary
                    else MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(22.dp)
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = contentColor,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (isSelected) MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f)
                    else MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ConstantDiagnosisResultCard(
    result: ConstantCalculationResult?,
    hasRequiredCoreData: Boolean,
    selectedConstant: VitalConstantType?,
    form: FormInputState,
    strings: AppStrings,
    onMeasuredHrChange: (String) -> Unit,
    onMeasuredRrChange: (String) -> Unit,
    onMeasuredSbpChange: (String) -> Unit,
    onMeasuredDbpChange: (String) -> Unit,
    onMeasuredTempChange: (String) -> Unit,
    onMeasuredSpo2Change: (String) -> Unit,
    onCreatinineChange: (String) -> Unit,
    onClearMeasured: (VitalConstantType) -> Unit,
    modifier: Modifier = Modifier
) {
    AnimatedContent(
        targetState = Triple(hasRequiredCoreData, selectedConstant, result),
        transitionSpec = {
            fadeIn(animationSpec = spring(stiffness = Spring.StiffnessMediumLow)) togetherWith
                fadeOut(animationSpec = spring(stiffness = Spring.StiffnessMedium))
        },
        label = "constant_result_anim",
        modifier = modifier.fillMaxWidth()
    ) { (hasCore, _, calcResult) ->
        if (!hasCore || calcResult == null) {
            MissingOrPromptCard(
                hasCoreData = hasCore,
                strings = strings
            )
        } else {
            val palette = severityColors(calcResult.severity)

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("constant_result_card"),
                shape = MaterialTheme.shapes.large,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                border = BorderStroke(1.5.dp, palette.border)
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    // Hero Numeric Output Banner
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        palette.background,
                                        MaterialTheme.colorScheme.surface
                                    )
                                )
                            )
                            .padding(18.dp)
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Icon(
                                        imageVector = iconForConstant(calcResult.type),
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(22.dp)
                                    )
                                    Text(
                                        text = strings.constantNames[calcResult.type].orEmpty(),
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }

                                // Severity Badge
                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = palette.background,
                                    border = BorderStroke(1.dp, palette.border)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(
                                            imageVector = palette.icon,
                                            contentDescription = null,
                                            tint = palette.text,
                                            modifier = Modifier.size(14.dp)
                                        )
                                        Text(
                                            text = severityLabel(calcResult.severity, strings),
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = palette.text
                                        )
                                    }
                                }
                            }

                            // Big Primary Numeric Value
                            Row(
                                verticalAlignment = Alignment.Bottom,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = calcResult.primaryValue,
                                    style = MaterialTheme.typography.displaySmall,
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.testTag("result_primary_value")
                                )
                                Text(
                                    text = calcResult.unit,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(bottom = 4.dp)
                                )
                            }

                            // Age-adjusted reference pill
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)
                            ) {
                                Text(
                                    text = "${strings.normalReferenceLabel}: ${calcResult.normalReferenceRange}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }

                    // Secondary Metrics Grid
                    if (calcResult.secondaryMetrics.isNotEmpty()) {
                        FlowRow(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            calcResult.secondaryMetrics.forEach { (label, value) ->
                                Surface(
                                    shape = MaterialTheme.shapes.small,
                                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                                ) {
                                    Column(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                    ) {
                                        Text(
                                            text = label,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                        Text(
                                            text = value,
                                            style = MaterialTheme.typography.titleSmall,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Optional Measured Reading Evaluator
                    MeasuredEvaluatorSection(
                        type = calcResult.type,
                        form = form,
                        strings = strings,
                        onMeasuredHrChange = onMeasuredHrChange,
                        onMeasuredRrChange = onMeasuredRrChange,
                        onMeasuredSbpChange = onMeasuredSbpChange,
                        onMeasuredDbpChange = onMeasuredDbpChange,
                        onMeasuredTempChange = onMeasuredTempChange,
                        onMeasuredSpo2Change = onMeasuredSpo2Change,
                        onCreatinineChange = onCreatinineChange,
                        onClearMeasured = { onClearMeasured(calcResult.type) }
                    )

                    HorizontalDivider(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                        color = MaterialTheme.colorScheme.outlineVariant
                    )

                    // Clinical Diagnosis Box
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 16.dp, end = 16.dp, bottom = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = strings.clinicalDiagnosisLabel,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Surface(
                            shape = MaterialTheme.shapes.small,
                            color = palette.background.copy(alpha = 0.7f),
                            border = BorderStroke(1.dp, palette.border.copy(alpha = 0.6f))
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = calcResult.diagnosisTitle,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = palette.text,
                                    modifier = Modifier.testTag("result_diagnosis_title")
                                )
                                Text(
                                    text = calcResult.diagnosisDetail,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }

                        // Actionable Clinical Guidance
                        if (calcResult.clinicalRecommendations.isNotEmpty()) {
                            Text(
                                text = strings.recommendationsLabel,
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                            calcResult.clinicalRecommendations.forEach { rec ->
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .padding(top = 7.dp)
                                            .size(6.dp)
                                            .clip(CircleShape)
                                            .background(MaterialTheme.colorScheme.primary)
                                    )
                                    Text(
                                        text = rec,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }

                        // Formula Basis
                        Text(
                            text = "${strings.formulaLabel}: ${calcResult.formulaBreakdown}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun MeasuredEvaluatorSection(
    type: VitalConstantType,
    form: FormInputState,
    strings: AppStrings,
    onMeasuredHrChange: (String) -> Unit,
    onMeasuredRrChange: (String) -> Unit,
    onMeasuredSbpChange: (String) -> Unit,
    onMeasuredDbpChange: (String) -> Unit,
    onMeasuredTempChange: (String) -> Unit,
    onMeasuredSpo2Change: (String) -> Unit,
    onCreatinineChange: (String) -> Unit,
    onClearMeasured: () -> Unit
) {
    val supportsMeasured = type in setOf(
        VitalConstantType.HEART_RATE,
        VitalConstantType.RESPIRATORY_RATE,
        VitalConstantType.BLOOD_PRESSURE,
        VitalConstantType.RENAL_FUNCTION,
        VitalConstantType.TEMP_SPO2
    )
    if (!supportsMeasured) return

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 16.dp, end = 16.dp, top = 12.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = strings.optionalMeasuredValueTitle,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.weight(1f)
            )
            TextButton(
                onClick = onClearMeasured,
                modifier = Modifier.heightIn(min = 40.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.Close,
                    contentDescription = strings.clearMeasuredButton,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(strings.clearMeasuredButton, style = MaterialTheme.typography.labelSmall)
            }
        }

        when (type) {
            VitalConstantType.HEART_RATE -> {
                MeasuredNumberField(
                    value = form.measuredHrInput,
                    onValueChange = onMeasuredHrChange,
                    label = strings.measuredHrLabel,
                    decimal = false,
                    testTag = "measured_hr_input"
                )
            }
            VitalConstantType.RESPIRATORY_RATE -> {
                MeasuredNumberField(
                    value = form.measuredRrInput,
                    onValueChange = onMeasuredRrChange,
                    label = strings.measuredRrLabel,
                    decimal = false,
                    testTag = "measured_rr_input"
                )
            }
            VitalConstantType.BLOOD_PRESSURE -> {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    MeasuredNumberField(
                        value = form.measuredSbpInput,
                        onValueChange = onMeasuredSbpChange,
                        label = strings.measuredSbpLabel,
                        decimal = false,
                        testTag = "measured_sbp_input",
                        modifier = Modifier.weight(1f)
                    )
                    MeasuredNumberField(
                        value = form.measuredDbpInput,
                        onValueChange = onMeasuredDbpChange,
                        label = strings.measuredDbpLabel,
                        decimal = false,
                        testTag = "measured_dbp_input",
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            VitalConstantType.RENAL_FUNCTION -> {
                MeasuredNumberField(
                    value = form.serumCreatinineInput,
                    onValueChange = onCreatinineChange,
                    label = strings.serumCreatinineLabel,
                    decimal = true,
                    testTag = "measured_scr_input"
                )
            }
            VitalConstantType.TEMP_SPO2 -> {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    MeasuredNumberField(
                        value = form.measuredTempInput,
                        onValueChange = onMeasuredTempChange,
                        label = strings.measuredTempLabel,
                        decimal = true,
                        testTag = "measured_temp_input",
                        modifier = Modifier.weight(1f)
                    )
                    MeasuredNumberField(
                        value = form.measuredSpo2Input,
                        onValueChange = onMeasuredSpo2Change,
                        label = strings.measuredSpo2Label,
                        decimal = false,
                        testTag = "measured_spo2_input",
                        modifier = Modifier.weight(1f)
                    )
                }
            }
            else -> Unit
        }
    }
}

@Composable
private fun MeasuredNumberField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    decimal: Boolean,
    testTag: String,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label, maxLines = 1, overflow = TextOverflow.Ellipsis) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(
            keyboardType = if (decimal) KeyboardType.Decimal else KeyboardType.Number
        ),
        shape = MaterialTheme.shapes.small,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
        ),
        modifier = modifier
            .fillMaxWidth()
            .testTag(testTag)
    )
}

@Composable
private fun MissingOrPromptCard(
    hasCoreData: Boolean,
    strings: AppStrings
) {
    Surface(
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.TouchApp,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier.size(24.dp)
                )
            }
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = if (hasCoreData) strings.selectConstantTitle else strings.missingDataPrompt,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Text(
                    text = if (hasCoreData) strings.selectConstantSubtitle else strings.missingDataDetail,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

private data class SeverityPalette(
    val background: Color,
    val border: Color,
    val text: Color,
    val icon: ImageVector
)

private fun severityColors(severity: ClinicalSeverity): SeverityPalette = when (severity) {
    ClinicalSeverity.NORMAL -> SeverityPalette(
        SeverityNormalBg, SeverityNormalBorder, SeverityNormalText, Icons.Filled.CheckCircle
    )
    ClinicalSeverity.INFO -> SeverityPalette(
        SeverityInfoBg, SeverityInfoBorder, SeverityInfoText, Icons.Filled.Info
    )
    ClinicalSeverity.CAUTION -> SeverityPalette(
        SeverityCautionBg, SeverityCautionBorder, SeverityCautionText, Icons.Filled.Warning
    )
    ClinicalSeverity.CRITICAL -> SeverityPalette(
        SeverityCriticalBg, SeverityCriticalBorder, SeverityCriticalText, Icons.Filled.Warning
    )
}

private fun severityLabel(severity: ClinicalSeverity, strings: AppStrings): String = when (severity) {
    ClinicalSeverity.NORMAL -> strings.severityNormal
    ClinicalSeverity.INFO -> strings.severityInfo
    ClinicalSeverity.CAUTION -> strings.severityCaution
    ClinicalSeverity.CRITICAL -> strings.severityCritical
}

fun iconForConstant(type: VitalConstantType): ImageVector = when (type) {
    VitalConstantType.HEART_RATE -> Icons.Filled.Favorite
    VitalConstantType.RESPIRATORY_RATE -> Icons.Filled.Air
    VitalConstantType.BLOOD_PRESSURE -> Icons.Filled.MonitorHeart
    VitalConstantType.BSA -> Icons.Filled.SquareFoot
    VitalConstantType.BMI_GROWTH -> Icons.Filled.Assessment
    VitalConstantType.MAINTENANCE_FLUIDS -> Icons.Filled.LocalDrink
    VitalConstantType.ENERGY_NEEDS -> Icons.Filled.LocalFireDepartment
    VitalConstantType.AIRWAY_RESUS -> Icons.Filled.MedicalServices
    VitalConstantType.RENAL_FUNCTION -> Icons.Filled.Science
    VitalConstantType.TEMP_SPO2 -> Icons.Filled.Thermostat
}
