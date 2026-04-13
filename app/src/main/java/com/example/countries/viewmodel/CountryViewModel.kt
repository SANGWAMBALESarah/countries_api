package com.example.countries.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.countries.data.Country
import com.example.countries.model.CountryApi
import kotlinx.coroutines.launch

class CountryViewModel : ViewModel(){
    private val _countries = MutableLiveData<List<Country>>(emptyList())
    val countries =  _countries

    private val api = CountryApi.create()

    init {
        fetchCountries()
    }

    private fun fetchCountries() {
        viewModelScope.launch {
            try {
                _countries.value = api.getCountries()
            } catch (e: Exception) {
                // Handle error
            }
        }
    }
}