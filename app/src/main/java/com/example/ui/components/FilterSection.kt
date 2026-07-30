package com.example.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.KingBed
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.JoseonEra
import com.example.data.model.KingCatalog

import androidx.compose.material3.ExperimentalMaterial3Api

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
fun FilterSection(
    selectedEra: JoseonEra,
    onSelectEra: (JoseonEra) -> Unit,
    selectedKing: String?,
    onSelectKing: (String?) -> Unit,
    selectedYear: Int?,
    onSelectYear: (Int?) -> Unit,
    onClearFilters: () -> Unit
) {
    var isKingMenuExpanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
    ) {
        // Era Tabs
        val eras = JoseonEra.entries.toTypedArray()
        val currentTabIndex = eras.indexOf(selectedEra)

        PrimaryTabRow(
            selectedTabIndex = if (currentTabIndex >= 0) currentTabIndex else 0,
            modifier = Modifier.fillMaxWidth()
        ) {
            eras.forEach { era ->
                Tab(
                    selected = selectedEra == era,
                    onClick = { onSelectEra(era) },
                    text = {
                        Text(
                            text = era.displayName.split(" ")[0], // e.g. "전체", "조선"
                            fontSize = 13.sp,
                            fontWeight = if (selectedEra == era) FontWeight.Bold else FontWeight.Normal
                        )
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Active Filter Chips Bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                // King Selector Dropdown Button
                OutlinedButton(
                    onClick = { isKingMenuExpanded = true },
                    shape = RoundedCornerShape(24.dp),
                    modifier = Modifier.testTag("king_filter_dropdown")
                ) {
                    Icon(
                        imageVector = Icons.Default.FilterList,
                        contentDescription = "왕별 필터",
                        modifier = Modifier.padding(end = 4.dp)
                    )
                    Text(
                        text = if (selectedKing != null) "국왕: $selectedKing" else "왕별 필터링",
                        fontSize = 13.sp
                    )
                }

                DropdownMenu(
                    expanded = isKingMenuExpanded,
                    onDismissRequest = { isKingMenuExpanded = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("전체 국왕") },
                        onClick = {
                            onSelectKing(null)
                            isKingMenuExpanded = false
                        }
                    )
                    KingCatalog.kings.forEach { king ->
                        DropdownMenuItem(
                            text = { Text("${king.name} (${king.reignPeriod})") },
                            onClick = {
                                onSelectKing(king.name)
                                isKingMenuExpanded = false
                            }
                        )
                    }
                }
            }

            if (selectedKing != null || selectedEra != JoseonEra.ALL || selectedYear != null) {
                IconButton(
                    onClick = onClearFilters,
                    modifier = Modifier.testTag("clear_filters_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "필터 초기화",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
        }

        // Selected active filters chips indicator
        if (selectedKing != null || selectedEra != JoseonEra.ALL || selectedYear != null) {
            FlowRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                if (selectedEra != JoseonEra.ALL) {
                    AssistChip(
                        onClick = { onSelectEra(JoseonEra.ALL) },
                        label = { Text(selectedEra.displayName, fontSize = 11.sp) },
                        trailingIcon = { Icon(Icons.Default.Close, contentDescription = null) },
                        colors = AssistChipDefaults.assistChipColors(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer
                        )
                    )
                }

                if (selectedKing != null) {
                    AssistChip(
                        onClick = { onSelectKing(null) },
                        label = { Text("국왕: $selectedKing", fontSize = 11.sp) },
                        trailingIcon = { Icon(Icons.Default.Close, contentDescription = null) },
                        colors = AssistChipDefaults.assistChipColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    )
                }

                if (selectedYear != null) {
                    AssistChip(
                        onClick = { onSelectYear(null) },
                        label = { Text("서기: ${selectedYear}년", fontSize = 11.sp) },
                        trailingIcon = { Icon(Icons.Default.Close, contentDescription = null) },
                        colors = AssistChipDefaults.assistChipColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    )
                }
            }
        }
    }
}
