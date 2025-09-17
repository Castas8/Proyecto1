package com.example.foodapp

object SampleData {
    val categories = listOf(
        Category("Fast Food", "franquicias-de-comida-rapida-img-790x440-04.jpg"),
        Category("Chinese", "franquicias-de-comida-rapida-img-790x440-04.jpg"),
        Category("Italian", "franquicias-de-comida-rapida-img-790x440-04.jpg"),
        Category("Desserts", "franquicias-de-comida-rapida-img-790x440-04.jpg"),
        Category("Drinks", "franquicias-de-comida-rapida-img-790x440-04.jpg")
    )

    val restaurants = listOf(
        Restaurant("Burger King", "franquicias-de-comida-rapida-img-790x440-04.jpg"),
        Restaurant("McDonald's", "franquicias-de-comida-rapida-img-790x440-04.jpg"),
        Restaurant("KFC", "franquicias-de-comida-rapida-img-790x440-04.jpg"),
        Restaurant("Domino's", "franquicias-de-comida-rapida-img-790x440-04.jpg"),
        Restaurant("Pizza Hut", "franquicias-de-comida-rapida-img-790x440-04.jpg")
    )

    val foods = listOf(
        Food("Whopper", "franquicias-de-comida-rapida-img-790x440-04.jpg", 4.5, 99.8),
        Food("Chicken Fries", "franquicias-de-comida-rapida-img-790x440-04.jpg", 4.3, 59.8),
        Food("Big Mac", "franquicias-de-comida-rapida-img-790x440-04.jpg", 4.6, 79.8),
        Food("McFlurry", "franquicias-de-comida-rapida-img-790x440-04.jpg", 4.7, 49.8),
        Food("Fries", "franquicias-de-comida-rapida-img-790x440-04.jpg", 4.2, 29.8)
    )
}
