package com.example.countries.ui

import androidx.compose.runtime.Composable

class CountryScreen {

    @Composable
    fun CountryApp(viewModel: CountryViewModel = viewModel()) {
        val countries by viewModel.countries.collectAsState()

        Scaffold(
            topBar = {
                TopAppBar(title = { Text("Liste des Pays") })
            }
        ) { padding ->
            LazyColumn(modifier = Modifier.padding(padding)) {
                items(countries) { country ->
                    CountryItem(country)
                }
            }
        }
    }

    @Composable
    fun CountryItem(country: Country) {
        Log.i("CountryItem", "CountryItem: ${country.flags.png}")
        Row(modifier = Modifier.padding(8.dp)) {
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(country.flags.png)
                    .crossfade(true)
                    .build(),
                contentDescription = "Country Flag",
                error = painterResource(R.drawable.error),
                placeholder = painterResource(R.drawable.load),

                )
            Spacer(modifier = Modifier.width(8.dp))

            Column {
                Text(text = country.name.common, style = MaterialTheme.typography.bodyMedium)
                Text(text = "Capitale: ${country.capital?.joinToString() ?: "N/A"}")
                Text(text = "Population: ${country.population}")
                Text(text = "Continent: ${country.continents.joinToString()}")
            }
        }
    }

}