# Instrucciones para Subir el Proyecto a GitHub

## Paso 1: Verificar configuración de Git
Asegúrate de que tu nombre y correo estén configurados:
```bash
git config --global user.name "Tu Nombre"
git config --global user.email "tu.email@example.com"
```

## Paso 2: Verificar estado del repositorio
El proyecto ya tiene un repositorio Git inicializado. Verifica el estado:
```bash
git status
```

## Paso 3: Agregar todos los archivos
```bash
git add .
```

## Paso 4: Hacer commit de los cambios
```bash
git commit -m "Implementación completa de PC1 - Práctica Calificada 01"
```

## Paso 5: Crear un repositorio en GitHub
1. Ve a https://github.com
2. Haz clic en el botón "New repository" (o +)
3. Nombre sugerido: `PRACTICA1MOVILES23200473`
4. Asegúrate de que el repositorio sea **PÚBLICO** (requisito obligatorio)
5. **NO inicialices** con README, .gitignore o licencia (ya existen localmente)
6. Haz clic en "Create repository"

## Paso 6: Conectar el repositorio local con GitHub
GitHub te mostrará las instrucciones. Copia la URL del repositorio y ejecuta:
```bash
git remote add origin https://github.com/TU_USUARIO/PRACTICA1MOVILES23200473.git
git branch -M main
git push -u origin main
```

## Paso 7: Verificar que se subió correctamente
Ve a la URL de tu repositorio en GitHub y verifica que todos los archivos estén allí.

## Paso 8: Enviar la URL
Copia la URL del repositorio (ejemplo: https://github.com/TU_USUARIO/PRACTICA1MOVILES23200473) y envíala según las instrucciones del docente.

## ⚠️ IMPORTANTE - Requisitos de la Práctica:
- ✅ El repositorio debe ser **PÚBLICO**
- ✅ Todos los commits deben estar realizados **antes de la hora límite**
- ✅ NO se aceptan commits después de la hora de entrega
- ✅ Solo enviar la URL del repositorio (no el código por correo)
- ✅ Verificar que el nombre y correo de Git estén correctamente configurados

## Archivos que deben estar en GitHub:
- ✅ Código fuente completo (app/src/)
- ✅ Archivos de configuración (build.gradle.kts, etc.)
- ✅ README.md con documentación
- ✅ .gitignore (para excluir archivos innecesarios)

## Archivos que NO deben subirse (ya están en .gitignore):
- ❌ /build/
- ❌ /.gradle/
- ❌ /.idea/ (excepto algunos archivos de configuración)
- ❌ local.properties
- ❌ Archivos compilados (.apk, .class, etc.)

