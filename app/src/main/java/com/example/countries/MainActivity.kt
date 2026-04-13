package com.example.countries

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.countries.ui.CountryScreen
import com.example.countries.ui.HomeScreen
import com.example.countries.ui.theme.CountriesTheme
import com.example.countries.viewmodel.CountryViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CountriesTheme {
                CountryApp()
            }
        }
    }
}

@Composable
fun CountryApp(viewModel: CountryViewModel = viewModel()) {
    val (currentScreen, setCurrentScreen) = remember { mutableStateOf("home") }

    when (currentScreen) {
        "home" -> {
            HomeScreen(
                onAllCountriesClick = {
                    viewModel.fetchCountries("all")
                    setCurrentScreen("countries")
                },
                onAfricaClick = {
                    viewModel.fetchCountries("africa")
                    setCurrentScreen("countries")
                }
            )
        }
        "countries" -> {
            CountryScreen(
                viewModel = viewModel,
                onBackClick = {
                    setCurrentScreen("home")
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CountryAppPreview() {
    CountriesTheme {
        CountryApp()
    }
}