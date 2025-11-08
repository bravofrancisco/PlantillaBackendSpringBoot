# 🗓️ Plan de Estudio – Spring Boot (Hoy 7:00–22:00)

**Meta del día:** Dominar **DTOs**, **manejo global de excepciones** y **relaciones entre entidades**  
*(sin usar ModelMapper ni MapStruct, todo manualmente).*

---

## 🕖 7:00 – 9:00 | Reforzar fundamentos de arquitectura + DTOs

**Objetivo:** Entender por qué existen los DTO y aplicarlos correctamente.

### ✅ Tareas
- 📘 Leer y entender:
    - Qué es un **DTO** y por qué no se debe exponer la entidad directamente.
    - Diferencias entre **Entity**, **DTO** y **Mapper** (aunque lo harás manualmente).
- 🧩 Crear un ejemplo en tu proyecto actual:
    - Crear un **DTO** para tu entidad (por ejemplo `ProductoDTO`).
    - Agregar constructores o métodos estáticos para convertir **Entity ↔ DTO** manualmente.
    - Modificar los controladores para devolver y recibir DTOs.
- 🧠 Probar los endpoints en **Postman** y verificar que los datos se transforman correctamente.

---

## 🕘 9:00 – 11:00 | Práctica intensiva con DTOs

**Objetivo:** Dominar el uso de DTOs en todas las operaciones CRUD.

### ✅ Tareas
- Implementar DTOs para **POST**, **GET**, **PUT** y **DELETE**.
- Agregar **validaciones** con anotaciones (`@NotNull`, `@Size`, `@Email`, etc.) directamente en el DTO.
- Manejar errores de validación correctamente.
- Probar en **Postman** que la estructura JSON coincide con lo esperado.

---

## ☕ 11:00 – 13:00 | Global Exception Handling

**Objetivo:** Aprender a manejar errores de forma profesional y global.

### ✅ Tareas
- Crear una clase `GlobalExceptionHandler` con `@ControllerAdvice`.
- Manejar excepciones comunes:
    - `EntityNotFoundException`
    - `MethodArgumentNotValidException`
    - `DataIntegrityViolationException`
- Personalizar las respuestas JSON de error, por ejemplo:

  **Ejemplo de respuesta JSON:**
  ```json
  {
    "timestamp": "2025-11-08T11:45:00",
    "message": "El producto no fue encontrado",
    "details": "/api/productos/15"
  }
  ```

- Verificar que todos los endpoints devuelven errores **limpios y consistentes**.

---

## 🍽️ 13:00 – 14:00 | Almuerzo / descanso

---

## 🕐 14:00 – 16:30 | Relaciones @OneToOne

**Objetivo:** Comprender las relaciones simples entre entidades.

### ✅ Tareas
- Crear dos entidades relacionadas (por ejemplo `Usuario` y `Perfil`).
- Implementar la relación con `@OneToOne` (tanto unidireccional como bidireccional).
- Guardar y recuperar datos desde **MySQL**.
- Devolver la relación en el **DTO** correspondiente.

---

## 🕟 16:30 – 18:00 | Relaciones @OneToMany

**Objetivo:** Entender las relaciones 1:N y cómo manejarlas con DTOs.

### ✅ Tareas
- Crear entidades como `Categoria` y `Producto`.
- Implementar `@OneToMany` y `@ManyToOne`.
- Practicar cómo devolver listas anidadas dentro de los DTOs.
- Probar inserciones y consultas en **MySQL**.

---

## 🛒 18:00 – 18:40 | Supermercado / descanso

---

## 🕕 18:40 – 20:30 | Relaciones @ManyToMany

**Objetivo:** Aprender relaciones más complejas (tablas intermedias).

### ✅ Tareas
- Crear entidades `Alumno` y `Curso`.
- Usar `@ManyToMany` con `@JoinTable`.
- Practicar cómo insertar y consultar datos con relaciones **N:N**.
- Analizar cómo se vería esto en los **DTOs** (listas de objetos).

---

## 🌙 20:30 – 22:00 | Integración y repaso final

**Objetivo:** Consolidar todo lo aprendido.

### ✅ Tareas
- Revisar todo tu código y refactorizar nombres o estructuras si es necesario.
- Documentar brevemente en un `README.md` lo aprendido hoy (**DTOs**, **excepciones**, **relaciones**).
- Verificar que todos los endpoints funcionen correctamente.
- Guardar o subir el proyecto a **GitHub/local**.
- Anotar temas que quedaron por reforzar para mañana.

---

## 🎯 Resultado final del día

Al terminar hoy tendrás un mini backend **estructurado como un proyecto real**, con:
- CRUD completo usando DTOs manuales.
- Manejo global de excepciones y validaciones.
- Relaciones entre entidades (`OneToOne`, `OneToMany`, `ManyToMany`).
- Código limpio, mantenible y profesional.
