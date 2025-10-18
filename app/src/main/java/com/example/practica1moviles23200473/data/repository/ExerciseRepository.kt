package com.example.practica1moviles23200473.data.repository

class ExerciseRepository {

    private val activitiesCalories = mapOf(
        "Correr" to 10,
        "Caminar" to 5,
        "Nadar" to 8,
        "Ciclismo" to 7,
        "Yoga" to 4
    )

    fun getActivities(): List<String> {
        return activitiesCalories.keys.toList()
    }

    fun calculateCalories(actividad: String, duracion: Int, intensidad: String): Double {
        val caloriasPorMin = activitiesCalories[actividad] ?: 0

        val factorIntensidad = when (intensidad) {
            "Baja" -> 0.8
            "Media" -> 1.0
            "Alta" -> 1.2
            else -> 1.0
        }

        return caloriasPorMin * duracion * factorIntensidad
    }

    fun validateDuracion(duracion: String): ValidationResult {
        if (duracion.isBlank()) {
            return ValidationResult.Error("La duración es obligatoria")
        }

        val duracionNumerico = duracion.toIntOrNull()
        if (duracionNumerico == null) {
            return ValidationResult.Error("La duración debe ser un número entero válido")
        }

        if (duracionNumerico <= 0) {
            return ValidationResult.Error("La duración debe ser un número positivo mayor a 0")
        }

        return ValidationResult.Success(duracionNumerico)
    }

    sealed class ValidationResult {
        data class Success<T>(val data: T) : ValidationResult()
        data class Error(val message: String) : ValidationResult()
    }
}

