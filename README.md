# 📚 Notas API — Web Service REST con Spring Boot

API REST para calcular la nota definitiva de un estudiante como promedio de tres notas.
Buenas, otra vez readme con AI para subir a Git Hub (Tambien instructivo por si lo necesita)
---

## ⚙️ Requisitos

| Herramienta | Versión mínima |
|-------------|----------------|
| Java JDK    | 17+            |
| Maven       | 3.8+           |

> Verifica tu instalación: `java -version` y `mvn -version`

---

## 🚀 Cómo ejecutar

### 1. Clonar o descomprimir el proyecto

```bash
cd notas-api
```

### 2. Compilar y ejecutar

```bash
mvn spring-boot:run
```

O compilar primero y luego ejecutar el JAR:

```bash
mvn clean package -DskipTests
java -jar target/notas-api-1.0.0.jar
```

El servidor arranca en: **http://localhost:8080**

### 3. Ejecutar tests

```bash
mvn test
```

---

## 🔗 Endpoint

```
GET http://localhost:8080/api/notas?nota1={n1}&nota2={n2}&nota3={n3}
```

### Parámetros

| Parámetro | Tipo   | Requerido | Rango  |
|-----------|--------|-----------|--------|
| nota1     | Double | ✅ Sí     | 0 – 5  |
| nota2     | Double | ✅ Sí     | 0 – 5  |
| nota3     | Double | ✅ Sí     | 0 – 5  |

---

## 📋 Ejemplos de prueba

### ✅ Caso exitoso

```
GET http://localhost:8080/api/notas?nota1=3.0&nota2=4.0&nota3=2.5
```

```json
{
  "estado": "correcto",
  "definitiva": 3.17
}
```

### ❌ Parámetro faltante

```
GET http://localhost:8080/api/notas?nota1=3.0&nota2=4.0
```

```json
{
  "estado": "error",
  "mensaje": "El parámetro 'nota3' es obligatorio y no fue enviado."
}
```

### ❌ Tipo incorrecto (texto en lugar de número)

```
GET http://localhost:8080/api/notas?nota1=abc&nota2=4.0&nota3=2.5
```

```json
{
  "estado": "error",
  "mensaje": "El parámetro 'nota1' debe ser un número decimal válido. Valor recibido: 'abc'."
}
```

### ❌ Nota fuera del rango 0-5

```
GET http://localhost:8080/api/notas?nota1=6.0&nota2=4.0&nota3=2.5
```

```json
{
  "estado": "error",
  "mensaje": "El parámetro 'nota1' debe estar entre 0.0 y 5.0. Valor recibido: 6.00."
}
```

### ❌ Nota negativa

```
GET http://localhost:8080/api/notas?nota1=-1.0&nota2=4.0&nota3=2.5
```

```json
{
  "estado": "error",
  "mensaje": "El parámetro 'nota1' debe estar entre 0.0 y 5.0. Valor recibido: -1.00."
}
```

---

## 🏗️ Arquitectura del proyecto

```
notas-api/
├── pom.xml
└── src/
    ├── main/
    │   ├── java/com/api/notas/
    │   │   ├── NotasApiApplication.java       ← Punto de entrada
    │   │   ├── config/
    │   │   │   └── CorsConfig.java            ← Configuración CORS
    │   │   ├── controller/
    │   │   │   └── NotaController.java        ← Capa de presentación (HTTP)
    │   │   ├── service/
    │   │   │   └── NotaService.java           ← Lógica de negocio
    │   │   ├── dto/
    │   │   │   └── NotaResponseDTO.java       ← Objeto de transferencia de datos
    │   │   └── exception/
    │   │       ├── NotaInvalidaException.java ← Excepción de negocio
    │   │       └── GlobalExceptionHandler.java← Manejador global de errores
    │   └── resources/
    │       └── application.properties
    └── test/
        └── java/com/api/notas/
            ├── controller/NotaControllerTest.java
            └── service/NotaServiceTest.java
```

---

## 🔄 Flujo del sistema

```
Cliente (Browser / Postman / cURL)
        │
        │ GET /api/notas?nota1=3.0&nota2=4.0&nota3=2.5
        ▼
┌─────────────────────┐
│  NotaController     │  ← Recibe y parsea parámetros HTTP
│  @RestController    │
└─────────┬───────────┘
          │ llama a
          ▼
┌─────────────────────┐
│  NotaService        │  ← Valida rango y calcula promedio
│  @Service           │
└─────────┬───────────┘
          │ retorna double o lanza NotaInvalidaException
          ▼
┌─────────────────────┐
│  NotaResponseDTO    │  ← Construye la respuesta JSON
└─────────┬───────────┘
          │
          ▼
     { "estado": "correcto", "definitiva": 3.17 }

Si hay error → GlobalExceptionHandler intercepta y responde:
     { "estado": "error", "mensaje": "..." }
```

---

## 📡 Prueba rápida con cURL

```bash
# Caso exitoso
curl "http://localhost:8080/api/notas?nota1=3.0&nota2=4.0&nota3=2.5"

# Parámetro faltante
curl "http://localhost:8080/api/notas?nota1=3.0&nota2=4.0"

# Nota fuera de rango
curl "http://localhost:8080/api/notas?nota1=6.0&nota2=3.0&nota3=2.0"

# Tipo incorrecto
curl "http://localhost:8080/api/notas?nota1=hola&nota2=3.0&nota3=2.0"
```
# notas_API
