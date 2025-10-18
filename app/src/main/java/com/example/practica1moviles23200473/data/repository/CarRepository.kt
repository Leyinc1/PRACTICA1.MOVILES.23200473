package com.example.practica1moviles23200473.data.repository

import com.example.practica1moviles23200473.data.model.Car

class CarRepository {
    fun getCars(): List<Car> {
        return listOf(
            Car(
                marca = "Ferrari",
                modelo = "F8 Tributo",
                precio = 280000.0,
                imageUrl = "https://images.unsplash.com/photo-1583121274602-3e2820c69888?w=800"
            ),
            Car(
                marca = "Lamborghini",
                modelo = "Huracán EVO",
                precio = 261274.0,
                imageUrl = "https://images.unsplash.com/photo-1544636331-e26879cd4d9b?w=800"
            ),
            Car(
                marca = "Porsche",
                modelo = "911 Turbo S",
                precio = 207000.0,
                imageUrl = "https://images.unsplash.com/photo-1503376780353-7e6692767b70?w=800"
            ),
            Car(
                marca = "McLaren",
                modelo = "720S",
                precio = 299000.0,
                imageUrl = "https://images.unsplash.com/photo-1568605117036-5fe5e7bab0b7?w=800"
            ),
            Car(
                marca = "Aston Martin",
                modelo = "DBS Superleggera",
                precio = 316300.0,
                imageUrl = "https://images.unsplash.com/photo-1606664515524-ed2f786a0bd6?w=800"
            ),
            Car(
                marca = "Chevrolet",
                modelo = "Corvette C8",
                precio = 62000.0,
                imageUrl = "https://images.unsplash.com/photo-1552519507-da3b142c6e3d?w=800"
            )
        )
    }

    fun getTotalPrice(): Double {
        return getCars().sumOf { it.precio }
    }
}

