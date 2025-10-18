package com.example.practica1moviles23200473.data.repository

class WaterRepository {

    fun calculateWaterIntake(peso: Double, genero: String): Double {
        val factor = when (genero) {
            "Masculino" -> 1.02
            "Femenino" -> 1.01
            else -> 1.00 // Sin especificar
        }
        return peso * 0.035 * factor
    }

    fun validatePeso(peso: String): ValidationResult {
        if (peso.isBlank()) {
            return ValidationResult.Error("El peso es obligatorio")
        }

        val pesoNumerico = peso.toDoubleOrNull()
        if (pesoNumerico == null) {
            return ValidationResult.Error("El peso debe ser un número válido")
        }

        if (pesoNumerico < 5 || pesoNumerico > 200) {
            return ValidationResult.Error("El peso debe estar entre 5 y 200 kg")
        }

        return ValidationResult.Success(pesoNumerico)
    }

    fun validateNombre(nombre: String): ValidationResult {
        if (nombre.isBlank()) {
            return ValidationResult.Error("El nombre es obligatorio")
        }
        return ValidationResult.Success(nombre)
    }

    sealed class ValidationResult {
        data class Success<T>(val data: T) : ValidationResult()
        data class Error(val message: String) : ValidationResult()
    }
}

