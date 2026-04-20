package edu.gvsu.cis.kmpi18n

import android.content.Context
import org.koin.java.KoinJavaComponent.getKoin
import java.text.NumberFormat
import java.util.Currency
import java.util.Locale

actual fun currentLokale(): String =
    getKoin().get<Context>().resources.configuration.locales[0].language

actual fun Double.toCurrency(): String {
    val currentLocale = Locale.getDefault()
    val cc = Currency.getInstance(currentLocale).currencyCode
    val formatter = NumberFormat.getCurrencyInstance().apply {
        Currency.getInstance(cc)
    }
    return formatter.format(this)
}

actual fun setLocaleTo(language: String, country: String) {
    Locale.setDefault(Locale(language, country))
}