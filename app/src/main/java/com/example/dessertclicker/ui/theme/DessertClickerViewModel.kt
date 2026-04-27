package com.example.dessertclicker.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.dessertclicker.data.Datasource
import com.example.dessertclicker.model.Dessert

class DessertClickerViewModel : ViewModel() {

    private val dessertList: List<Dessert> = Datasource.dessertList

    var uiState by mutableStateOf(
        DessertClickerUiState(
            currentDessertImageId = dessertList[0].imageId,
            currentDessertPrice = dessertList[0].price
        )
    )
        private set

    fun onDessertClicked() {
        val revenue = uiState.revenue + uiState.currentDessertPrice
        val dessertsSold = uiState.dessertsSold + 1
        val dessertToShow = determineDessertToShow(dessertList, dessertsSold)

        uiState = uiState.copy(
            revenue = revenue,
            dessertsSold = dessertsSold,
            currentDessertImageId = dessertToShow.imageId,
            currentDessertPrice = dessertToShow.price
        )
    }

    private fun determineDessertToShow(
        desserts: List<Dessert>,
        dessertsSold: Int
    ): Dessert {
        var dessertToShow = desserts.first()
        for (dessert in desserts) {
            if (dessertsSold >= dessert.startProductionAmount) {
                dessertToShow = dessert
            } else {
                break
            }
        }
        return dessertToShow
    }
}

