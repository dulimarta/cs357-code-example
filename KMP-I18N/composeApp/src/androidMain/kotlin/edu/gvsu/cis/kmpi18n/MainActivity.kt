package edu.gvsu.cis.kmpi18n

import android.content.Context
import android.content.res.Configuration
import android.media.audiofx.DynamicsProcessing
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.os.LocaleListCompat
import org.koin.android.ext.koin.androidContext
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
//        val appLocale = LocaleListCompat.forLanguageTags("nl")
//        AppCompatDelegate.setApplicationLocales(appLocale)
        setContent {
            App() {
                androidContext(this@MainActivity.applicationContext)
            }
        }
    }

//    override fun attachBaseContext(newBase: Context?) {
//        val newConfig = Configuration(newBase?.resources?.configuration)
//            .apply {
//                setLocale(Locale("nl"))
//            }
//        super.attachBaseContext(newBase?.createConfigurationContext(newConfig))
//    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    App()
}