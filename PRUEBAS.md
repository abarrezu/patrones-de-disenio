# Guía de Pruebas - Biblioteca Hexagonal

## Cómo usar los curls

### Opción 1: Copiar y pegar los curls
1. Abre el archivo `postman-curls.md`
2. Copia cada curl y ejecútalo en tu terminal o PowerShell
3. Observa las respuestas JSON

### Opción 2: Importar colección en Postman
1. Abre Postman
2. Click en "Import"
3. Selecciona el archivo `Biblioteca-Hexagonal.postman_collection.json`
4. La colección se importará con todas las requests organizadas

## Flujo de Prueba Recomendado

### 1. Primero crear algunos libros
```bash
# Libro de ficción
curl -X POST http://localhost:8080/api/libros -H "Content-Type: application/json" -d '{"titulo": "Cien años de soledad", "autor": "Gabriel García Márquez", "isbn": "978-84-376-0494-7", "tipo": "FICCION", "formato": "FISICO", "fechaPublicacion": "1967-06-05"}'

# Libro técnico
curl -X POST http://localhost:8080/api/libros -H "Content-Type: application/json" -d '{"titulo": "Clean Architecture", "autor": "Robert C. Martin", "isbn": "978-0-13-449416-6", "tipo": "TECNICO", "formato": "FISICO", "fechaPublicacion": "2017-09-20"}'
```

### 2. Verificar que se crearon
```bash
curl -X GET http://localhost:8080/api/libros
```

### 3. Probar búsquedas
```bash
# Por título
curl -X GET "http://localhost:8080/api/libros/buscar?titulo=Clean"

# Por autor
curl -X GET "http://localhost:8080/api/libros/buscar?autor=Robert"

# Por tipo
curl -X GET "http://localhost:8080/api/libros/buscar?tipo=FICCION"
```

### 4. Probar préstamos
```bash
# Prestar un libro
curl -X POST http://localhost:8080/api/libros/prestar -H "Content-Type: application/json" -d '{"isbn": "978-84-376-0494-7", "usuarioEmail": "usuario@biblioteca.com"}'

# Verificar que cambió el estado
curl -X GET "http://localhost:8080/api/libros/buscar?isbn=978-84-376-0494-7"
```

### 5. Devolver el libro
```bash
curl -X POST http://localhost:8080/api/libros/devolver -H "Content-Type: application/json" -d '{"isbn": "978-84-376-0494-7", "usuarioEmail": "usuario@biblioteca.com"}'
```

## Respuestas Esperadas

### Al crear un libro:
```json
{
  "id": 1,
  "titulo": "Clean Architecture",
  "autor": "Robert C. Martin",
  "isbn": "978-0-13-449416-6",
  "tipo": "TECNICO",
  "formato": "FISICO",
  "estado": "DISPONIBLE",
  "fechaPublicacion": "2017-09-20"
}
```

### Al listar libros:
```json
[
  {
    "id": 1,
    "titulo": "Cien años de soledad",
    "autor": "Gabriel García Márquez",
    "isbn": "978-84-376-0494-7",
    "tipo": "FICCION",
    "formato": "FISICO",
    "estado": "DISPONIBLE",
    "fechaPublicacion": "1967-06-05"
  },
  {
    "id": 2,
    "titulo": "Clean Architecture",
    "autor": "Robert C. Martin",
    "isbn": "978-0-13-449416-6",
    "tipo": "TECNICO",
    "formato": "FISICO",
    "estado": "DISPONIBLE",
    "fechaPublicacion": "2017-09-20"
  }
]
```

### Al prestar un libro:
```json
{
  "libroId": 1,
  "isbn": "978-84-376-0494-7",
  "usuarioEmail": "usuario@biblioteca.com",
  "fechaPrestamo": "2025-09-12T10:30:00",
  "fechaDevolucionEsperada": "2025-09-26T10:30:00"
}
```

## Patrones de Diseño en Acción

Durante las pruebas podrás observar estos patrones funcionando:

1. **Singleton**: Una sola instancia de conexión a base de datos
2. **Builder**: Construcción flexible de objetos Libro
3. **Factory Method**: Creación de diferentes tipos de validadores
4. **Abstract Factory**: Familia de objetos relacionados (LibroFactory)
5. **Strategy**: Diferentes estrategias de búsqueda (por título, autor, tipo)
6. **Observer**: Notificaciones cuando cambia el estado de un libro
7. **Decorator**: Funcionalidades adicionales a los libros
8. **Chain of Responsibility**: Cadena de validación
9. **Adapter**: Adaptación entre capas de la arquitectura hexagonal

## Troubleshooting

### Si la aplicación no responde:
- Verifica que esté ejecutándose: `curl http://localhost:8080/api/libros`
- Revisa la consola donde ejecutaste `mvn spring-boot:run`

### Si obtienes errores 400:
- Verifica el formato JSON
- Asegúrate de que los valores de enum sean correctos (FICCION, TECNICO, etc.)

### Si obtienes errores 500:
- Revisa los logs de la aplicación
- Verifica que el ISBN sea único al crear libros
