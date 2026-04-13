package com.example.countries.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.countries.data.Country
import com.example.countries.model.CountryApi
import kotlinx.coroutines.launch

class CountryViewModel : ViewModel(){
    private val _countries = MutableLiveData<List<Country>>(emptyList())
    val countries = _countries

    private val _filteredCountries = MutableLiveData<List<Country>>(emptyList())
    val filteredCountries = _filteredCountries

    private val _searchQuery = MutableLiveData<String>("")
    val searchQuery = _searchQuery

    private val _isLoading = MutableLiveData<Boolean>(false)
    val isLoading = _isLoading

    private val api = CountryApi.create()

    fun fetchCountries(region: String = "all") {
        _isLoading.value = true
        viewModelScope.launch {
            try {
                val result = when (region) {
                    "africa" -> api.getAfricaCountries()
                    "all" -> api.getAllCountries()
                    else -> api.getAllCountries()
                }
                _countries.value = result
                filterCountries()
            } catch (e: Exception) {
                _countries.value = emptyList()
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
        filterCountries()
    }

    private fun filterCountries() {
        val query = _searchQuery.value?.lowercase() ?: ""
        val filtered = _countries.value?.filter { country ->
            country.name.common.lowercase().contains(query)
        } ?: emptyList()
        _filteredCountries.value = filtered
    }
}