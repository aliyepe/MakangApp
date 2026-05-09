package com.example.makangapp

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.runtime.structuralEqualityPolicy

open class MainViewModel : ViewModel() {
    // Add your ViewModel logic here
    var userName by mutableStateOf("")
        private set

    var greetingMessage by mutableStateOf("")
        private set

    fun onUserNameChange(newValue: String) {
        userName = newValue
    }

    fun onSubmit() {
        greetingMessage = "Hello, $userName! Welcome to Makang"
    }

}

class StoreViewModel : ViewModel() {
    var storeName by mutableStateOf("My Store")
        private set

    fun updateStoreName(newName: String) {
        storeName = newName
    }
}

class CheckoutViewModel : ViewModel() {
    var deliveryAddress by mutableStateOf("")
        private set

    var selectedPayment by mutableStateOf("Cash")
        private set

    var orderPlaced by mutableStateOf(false)
        private set

    var orderItems by mutableStateOf<List<OrderItem>>(emptyList())
    private set


    data class OrderItem(
        val name: String,
        val quantity: Int,
        val price: Double
    )

    val subtotal: Double
        get() = orderItems.sumOf { it.price * it.quantity }
    val deliveryFee = 3.00
    val total: Double
        get() = subtotal + deliveryFee


    fun updateOrderItems(items: List<OrderItem>) {
        orderItems = items
    }

    fun onAddressChange(newAddress: String) {
        deliveryAddress = newAddress
    }


    fun onPaymentChange(method: String) {
        selectedPayment = method
    }

    fun onPlaceOrder() {
        orderPlaced = true
    }

    fun resetOrder() {
        orderPlaced = false
    }



}


class OrderModel : ViewModel() {

    data class MenuItem(
        val id: Int,
        val name: String,
        val description: String,
        val price: Double,
        val category: String
    )

    val menuItems = listOf(
        MenuItem(1, "McDonald - Surprise Super Meal Bag", "Fragrant rice with sambal, egg & anchovies", 5.00, "McDonald"),
        MenuItem(2, "McDonald - McChicken Burger", "Crispy chicken burger with lettuce & mayo", 5.00, "McDonald"),
        MenuItem(3, "McDonald - Fries Large", "Golden crispy large fries", 4.00, "McDonald"),

        MenuItem(4, "KFC - Crispy Chicken Leg", "Crispy fried chicken leg", 7.00, "KFC"),
        MenuItem(5, "KFC - Zinger Burger", "Spicy crispy chicken burger", 7.00, "KFC"),
        MenuItem(6, "KFC - Coleslaw", "Creamy coleslaw side dish", 3.00, "KFC"),

        MenuItem(7, "A&W - Crispy Chicken Tender", "Golden crispy chicken tenders", 4.00, "A&W"),
        MenuItem(8, "A&W - Coney Dog", "Hot dog with chili sauce", 4.00, "A&W"),
        MenuItem(9, "A&W - Root Beer Float", "Classic A&W root beer with ice cream", 5.00, "A&W"),

        MenuItem(10, "Subway - Fish Mayo Wrapper", "Fish mayo wrapped in soft tortilla", 3.00, "Subway"),
        MenuItem(11, "Subway - Chicken Teriyaki Sub", "Grilled chicken with teriyaki sauce", 3.00, "Subway"),
        MenuItem(12, "Subway - Veggie Delight", "Fresh garden vegetables sub", 4.00, "Subway"),

        MenuItem(13, "Bakers Cottage - Whole Chicken", "Freshly roasted whole chicken", 8.00, "Bakers Cottage"),
        MenuItem(14, "Bakers Cottage - Bread Loaf", "Freshly baked white bread loaf", 5.00, "Bakers Cottage"),
        MenuItem(15, "Bakers Cottage - Cream Puff", "Soft cream puff pastry", 3.00, "Bakers Cottage")
    )
}


