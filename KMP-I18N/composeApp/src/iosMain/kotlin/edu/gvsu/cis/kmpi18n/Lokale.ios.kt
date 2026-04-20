package edu.gvsu.cis.kmpi18n

import platform.Foundation.NSLocale
import platform.Foundation.NSNumber
import platform.Foundation.NSNumberFormatter
import platform.Foundation.NSNumberFormatterCurrencyStyle
import platform.Foundation.NSUserDefaults
import platform.Foundation.currentLocale
import platform.Foundation.languageCode

actual fun currentLokale(): String =
    NSLocale.currentLocale.languageCode
fun String.vowelOnly(): String =
    this.filter { it == 'a' || it == 'e' }

actual fun Double.toCurrency(): String {
    val defaults = NSUserDefaults.standardUserDefaults
    val lang = defaults.stringForKey("AppLanguage")
    val country = defaults.stringForKey("AppCountry")
    val newLoc = NSLocale("${lang}_${country}")
    val currencyFormatter = NSNumberFormatter().apply {
        numberStyle = NSNumberFormatterCurrencyStyle
        locale = newLoc
    }
    val formattedCurrency = currencyFormatter.stringFromNumber(NSNumber(this))

    return formattedCurrency ?: "???"
}

actual fun setLocaleTo(language: String, country: String) {
    NSUserDefaults.standardUserDefaults.apply {
        setObject(language, "AppLanguage")
        setObject(country, "AppCountry")
        setObject(arrayListOf(language), "AppleLanguages")
    }
}
