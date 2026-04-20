package edu.gvsu.cis.kmpi18n

expect fun currentLokale(): String
expect fun setLocaleTo(language: String, country: String)
expect fun Double.toCurrency(): String
