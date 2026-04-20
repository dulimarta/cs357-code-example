package edu.gvsu.cis.kmpi18n

import androidx.lifecycle.ViewModel
import kmpi18n.composeapp.generated.resources.Res
import kmpi18n.composeapp.generated.resources.idn
import kmpi18n.composeapp.generated.resources.isr
import kmpi18n.composeapp.generated.resources.nld
import kmpi18n.composeapp.generated.resources.usa
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import org.jetbrains.compose.resources.StringResource

data class Region(
//    val name: String,
    val countryCode: String, val languageCode: String,
    val resId: StringResource
)

class AppViewModel : ViewModel() {
    val supportedRegions = listOf(
        Region(
             countryCode = "us", languageCode = "en",
            resId = Res.string.usa
        ),
        Region(/* "Indonesia" */ countryCode = "id", languageCode = "id",
            resId = Res.string.idn),
        Region(/* "Netherlands" */ countryCode = "nl", languageCode = "nl", resId = Res.string.nld),
        Region(/* "Israel" */ countryCode = "il", languageCode = "he", resId = Res.string.isr)
    )

    private val _revenue = MutableStateFlow(123456789.0)
    val revenue = _revenue.asStateFlow()

    private val _selectedRegion = MutableStateFlow(supportedRegions[0])
    val selectedRegion = _selectedRegion.asStateFlow()
    fun updateRegion(id: StringResource) {
        val pos = supportedRegions.indexOfFirst {
            it.resId == id
        }
        if (pos >= 0) {
            _selectedRegion.update { supportedRegions[pos] }
            val z = Pair(
                supportedRegions[pos].languageCode,
                supportedRegions[pos].countryCode
            )
            setLocaleTo(z.first, z.second)
//            LocalAppLocale.update(z)
        }
    }
}