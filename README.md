# PRÁCTICA CALIFICADA 01 - Desarrollo de Aplicaciones Móviles

## Alumno
**Código:** 23200473

## Descripción del Proyecto
Aplicación Android desarrollada en Kotlin con Jetpack Compose que implementa tres funcionalidades principales:

1. **Calculadora de Consumo de Agua** - Calcula la cantidad de agua recomendada según peso y género
2. **Registro de Actividad Física** - Calcula calorías quemadas según tipo de ejercicio, duración e intensidad
3. **Catálogo de Autos Deportivos** - Muestra una lista de autos deportivos con imágenes y precios

## Tecnologías Utilizadas
- **Kotlin**
- **Jetpack Compose** - UI moderna y declarativa
- **Navigation Compose** - Sistema de navegación entre pantallas
- **Material Design 3** - Componentes UI modernos
- **Coil** - Carga de imágenes desde URLs
- **MVVM Clean Architecture** - Separación en capas data/presentation

## Estructura del Proyecto
```
app/src/main/java/com/example/practica1moviles23200473/
├── data/
│   ├── model/
│   │   └── Car.kt
│   ├── local/
│   ├── repository/
│   └── services/
├── presentation/
│   ├── navigation/
│   │   ├── AppScreens.kt
│   │   └── AppNavigation.kt
│   ├── home/
│   │   └── MenuScreen.kt
│   ├── water/
│   │   └── WaterScreen.kt
│   ├── exercise/
│   │   └── ExerciseScreen.kt
│   ├── cars/
│   │   └── CarsScreen.kt
│   ├── auth/
│   ├── components/
│   ├── favorites/
│   └── permission/
├── ui/
│   └── theme/
└── MainActivity.kt
```

## Funcionalidades Implementadas

### Pantalla 0: Menú Principal (2 puntos)
- ✅ 3 botones de navegación hacia cada funcionalidad
- ✅ Diseño limpio y centrado
- ✅ Navegación funcional

### Pantalla 1: Calculadora de Agua (4 puntos)
- ✅ Campo de texto para nombre
- ✅ Campo de texto para peso (kg)
- ✅ RadioButtons para género (Masculino/Femenino/Sin especificar)
- ✅ Factores de género: Masculino=1.02, Femenino=1.01, Sin especificar=1.00
- ✅ Fórmula: `Litros = Peso * 0.035 * factor_genero`
- ✅ Validaciones:
  - Todos los campos obligatorios
  - Peso entre 5 y 200 kg
  - Mensajes de error con Snackbar
- ✅ Resultado mostrado en Card
- ✅ Botón regresar al menú

### Pantalla 2: Registro de Actividad Física (6 puntos)
- ✅ DropdownMenu para tipo de actividad (Correr, Caminar, Nadar, Ciclismo, Yoga)
- ✅ Calorías por minuto: Correr=10, Caminar=5, Nadar=8, Ciclismo=7, Yoga=4
- ✅ Campo de texto para duración (minutos)
- ✅ RadioButtons para intensidad (Baja/Media/Alta)
- ✅ Factores de intensidad: Baja=0.8, Media=1.0, Alta=1.2
- ✅ Fórmula: `Calorías = cal_por_min * duración * factor_intensidad`
- ✅ Validaciones:
  - Todos los campos obligatorios
  - Duración debe ser entero positivo
  - Mensajes de error con Snackbar
- ✅ Resultado mostrado en Card
- ✅ Botón regresar al menú

### Pantalla 3: Catálogo de Autos Deportivos (8 puntos)
- ✅ Data Class `Car` con: marca, modelo, precio, imageUrl
- ✅ Mock data de 6 autos deportivos:
  - Ferrari F8 Tributo
  - Lamborghini Huracán EVO
  - Porsche 911 Turbo S
  - McLaren 720S
  - Aston Martin DBS Superleggera
  - Chevrolet Corvette C8
- ✅ LazyColumn con Cards
- ✅ Imágenes cargadas desde URLs con Coil
- ✅ Cálculo del costo total
- ✅ Botón regresar al menú

## Dependencias Principales
```kotlin
implementation("androidx.navigation:navigation-compose:2.8.4")
implementation("io.coil-kt:coil-compose:2.5.0")
implementation("androidx.compose.material3:material3")
```

## Requisitos
- Android Studio (última versión)
- Kotlin 2.0.21
- Min SDK: 33
- Target SDK: 36
- Compilación SDK: 36

## Instalación
1. Clonar el repositorio
2. Abrir en Android Studio
3. Sincronizar Gradle
4. Ejecutar en emulador o dispositivo físico

## Notas de Implementación
- Todas las validaciones implementadas según especificaciones
- Navegación completa entre todas las pantallas
- Permisos de internet configurados para carga de imágenes
- Diseño responsivo y Material Design 3
- Código limpio y organizado por capas

## Fecha de Entrega
18 de Octubre, 2025

