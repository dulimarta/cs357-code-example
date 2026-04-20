package edu.gvsu.cis.kmpi18n

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.LocalViewConfiguration
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import kmpi18n.composeapp.generated.resources.Res
import kmpi18n.composeapp.generated.resources.month_count
import kmpi18n.composeapp.generated.resources.select_country
import kmpi18n.composeapp.generated.resources.switch_locale
import kmpi18n.composeapp.generated.resources.total_revenue
import org.jetbrains.compose.resources.pluralStringResource
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.KoinApplication
import org.koin.dsl.KoinAppDeclaration
import kotlin.random.Random


@Composable
@Preview
fun App(koinDsl: KoinAppDeclaration? = null) {
    KoinApplication(application = {
        koinDsl?.invoke(this)
    }) {
        MaterialTheme {
            val viewModel = viewModel { AppViewModel() }
            LokaleScreen(viewModel = viewModel)
        }
    }
}

@Composable
fun LokaleScreen(modifier: Modifier = Modifier, viewModel: AppViewModel) {
    val revenue by viewModel.revenue.collectAsState()
    val regions = viewModel.supportedRegions
    val selectedRegion by viewModel.selectedRegion.collectAsState()
    var newSelection by remember { mutableStateOf(selectedRegion) }
    val revenueFormatted by remember(selectedRegion) {
        derivedStateOf {
            revenue.toCurrency()
        }
    }
    val monthCount = Random.nextInt(0, 5)
    CompositionLocalProvider(
        LocalLayoutDirection provides
                // Switch to RTL for Hebrew
                if (selectedRegion.languageCode == "he")
                    LayoutDirection.Rtl else LayoutDirection.Ltr
    ) {
        Column(
            modifier = modifier
                .background(MaterialTheme.colorScheme.primaryContainer)
                .safeContentPadding()
                .fillMaxSize(),
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                stringResource(Res.string.select_country),
                fontSize = 20.sp
            )
            Column(
                modifier = Modifier.selectableGroup().fillMaxWidth(),
                horizontalAlignment = Alignment.Start
            ) {
                regions.forEach { r ->
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.selectable(
                            selected = (r == newSelection),
                            onClick = { newSelection = r }, role = Role.RadioButton
                        )
                    ) {
                        RadioButton(
                            onClick = null,
                            selected = r == newSelection
                        )
                        Text(stringResource(r.resId))
                    }
                }
            }
            Button(
                modifier = Modifier.align(Alignment.CenterHorizontally),
                onClick = { viewModel.updateRegion(newSelection.resId) }) {
                // Without the key(), the Text inside the button won't update on recomposition
                // Other Text updates correctly but this one.
                key(selectedRegion) {
                    Text(stringResource(Res.string.switch_locale))
                }
            }

            Column(modifier = Modifier.fillMaxWidth()) {
                Text(buildString {
                    // Append in the order of how the words are pronounced,
                    // not in the order of their visibility
                    append(stringResource(resource = Res.string.total_revenue))
                    append(" ")
                    append(revenueFormatted)
                    append(" (")
                    append(pluralStringResource(Res.plurals.month_count, quantity = monthCount, monthCount))
                    append(")")
                })
            }
        }
    }

}