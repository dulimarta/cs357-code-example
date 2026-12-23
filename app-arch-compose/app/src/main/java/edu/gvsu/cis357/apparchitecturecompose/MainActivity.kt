package edu.gvsu.cis357.apparchitecturecompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import edu.gvsu.cis357.apparchitecturecompose.ui.theme.AppArchitectureComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val myViewModel by viewModels<TicketViewModel>()
        setContent {
            AppArchitectureComposeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    TicketScreen(Modifier.padding(innerPadding),
//                        myViewModel)
//                    TicketScreenByCategory(Modifier.padding(innerPadding),
//                        myViewModel)
                    RememberName(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

