# Biblioteca Hexagonal - Curls para Postman

La aplicación está ejecutándose en `http://localhost:8080`

## 1. Crear un Libro (POST)

### Crear Libro de Ficción
```bash
curl -X POST http://localhost:8080/api/libros \
  -H "Content-Type: application/json" \
  -d '{
    "titulo": "Cien años de soledad",
    "autor": "Gabriel García Márquez",
    "isbn": "978-84-376-0494-7",
    "tipo": "FICCION",
    "formato": "FISICO",
    "añoPublicacion": 1967,
    "numeroPaginas": 471
  }'
```

### Crear Libro de No Ficción
```bash
curl -X POST http://localhost:8080/api/libros \
  -H "Content-Type: application/json" \
  -d '{
    "titulo": "Sapiens: De animales a dioses",
    "autor": "Yuval Noah Harari",
    "isbn": "978-84-9992-275-6",
    "tipo": "NO_FICCION",
    "formato": "DIGITAL",
    "añoPublicacion": 2011,
    "numeroPaginas": 496
  }'
```

### Crear Libro Académico
```bash
curl -X POST http://localhost:8080/api/libros \
  -H "Content-Type: application/json" \
  -d '{
    "titulo": "Clean Architecture",
    "autor": "Robert C. Martin",
    "isbn": "978-0-13-449416-6",
    "tipo": "ACADEMICO",
    "formato": "FISICO",
    "añoPublicacion": 2017,
    "numeroPaginas": 432
  }'
```

### Crear Libro de Referencia
```bash
curl -X POST http://localhost:8080/api/libros \
  -H "Content-Type: application/json" \
  -d '{
    "titulo": "Design Patterns: Elements of Reusable Object-Oriented Software",
    "autor": "Gang of Four",
    "isbn": "978-0-201-63361-0",
    "tipo": "REFERENCIA",
    "formato": "DIGITAL",
    "añoPublicacion": 1994,
    "numeroPaginas": 395
  }'
```

## 2. Listar Todos los Libros (GET)

```bash
curl -X GET http://localhost:8080/api/libros
```

## 3. Buscar Libros por Título (GET)

```bash
curl -X GET "http://localhost:8080/api/libros/buscar?titulo=Cien%20años"
```

```bash
curl -X GET "http://localhost:8080/api/libros/buscar?titulo=Clean"
```

## 4. Buscar Libros por Autor (GET)

```bash
curl -X GET "http://localhost:8080/api/libros/buscar?autor=Gabriel%20García%20Márquez"
```

```bash
curl -X GET "http://localhost:8080/api/libros/buscar?autor=Robert"
```

## 5. Buscar Libros por Tipo (GET)

```bash
curl -X GET "http://localhost:8080/api/libros/buscar?tipo=FICCION"
```

```bash
curl -X GET "http://localhost:8080/api/libros/buscar?tipo=TECNICO"
```

## 6. Buscar Libros por ISBN (GET)

```bash
curl -X GET "http://localhost:8080/api/libros/buscar?isbn=978-84-376-0494-7"
```

## 7. Prestar un Libro (POST)

```bash
curl -X POST http://localhost:8080/api/libros/prestar \
  -H "Content-Type: application/json" \
  -d '{
    "isbn": "978-84-376-0494-7",
    "usuarioEmail": "usuario@biblioteca.com"
  }'
```

```bash
curl -X POST http://localhost:8080/api/libros/prestar \
  -H "Content-Type: application/json" \
  -d '{
    "isbn": "978-0-13-449416-6",
    "usuarioEmail": "estudiante@universidad.edu"
  }'
```

## 8. Devolver un Libro (POST)

```bash
curl -X POST http://localhost:8080/api/libros/devolver \
  -H "Content-Type: application/json" \
  -d '{
    "isbn": "978-84-376-0494-7",
    "usuarioEmail": "usuario@biblioteca.com"
  }'
```

```bash
curl -X POST http://localhost:8080/api/libros/devolver \
  -H "Content-Type: application/json" \
  -d '{
    "isbn": "978-0-13-449416-6",
    "usuarioEmail": "estudiante@universidad.edu"
  }'
```

## 9. Verificar Estado de un Libro

```bash
curl -X GET "http://localhost:8080/api/libros/buscar?isbn=978-84-376-0494-7"
```

---

## Flujo de Prueba Completo

### Paso 1: Crear libros de prueba
Ejecuta todos los curls de la sección 1 para crear 4 libros diferentes.

### Paso 2: Verificar la creación
```bash
curl -X GET http://localhost:8080/api/libros
```

### Paso 3: Probar búsquedas
Ejecuta los curls de las secciones 3, 4, 5 y 6 para probar diferentes tipos de búsqueda.

### Paso 4: Probar préstamos
Ejecuta los curls de la sección 7 para prestar libros.

### Paso 5: Verificar estados
```bash
curl -X GET http://localhost:8080/api/libros
```

### Paso 6: Devolver libros
Ejecuta los curls de la sección 8 para devolver los libros prestados.

### Paso 7: Verificar devoluciones
```bash
curl -X GET http://localhost:8080/api/libros
```

---

## Datos de Prueba Incluidos

- **Cien años de soledad** - Gabriel García Márquez (FICCION, FISICO)
- **Sapiens** - Yuval Noah Harari (NO_FICCION, DIGITAL)
- **Clean Architecture** - Robert C. Martin (ACADEMICO, FISICO)
- **Design Patterns** - Gang of Four (REFERENCIA, DIGITAL)

---

## Valores Válidos para Enums

### TipoLibro
- FICCION
- NO_FICCION
- TECNICO (usar ACADEMICO en los datos)
- BIOGRAFIA
- HISTORIA
- ACADEMICO
- REFERENCIA

### FormatoLibro
- FISICO
- DIGITAL
- AUDIO

### EstadoLibro (manejado automáticamente)
- DISPONIBLE
- PRESTADO
- RESERVADO

## 4. Buscar Libros por Autor (GET)

```bash
curl -X GET "http://localhost:8080/api/libros/buscar?autor=Gabriel%20García%20Márquez"
```

```bash
curl -X GET "http://localhost:8080/api/libros/buscar?autor=Robert"
```

## 5. Prestar un Libro (POST)

### Prestar Libro por ISBN
```bash
curl -X POST http://localhost:8080/api/libros/prestar \
  -H "Content-Type: application/json" \
  -d '{
    "isbn": "978-84-376-0494-7",
    "nombreUsuario": "Juan Pérez"
  }'
```

### Prestar otro libro
```bash
curl -X POST http://localhost:8080/api/libros/prestar \
  -H "Content-Type: application/json" \
  -d '{
    "isbn": "978-0-13-449416-6",
    "nombreUsuario": "María González"
  }'
```

## 6. Devolver un Libro (POST)

### Devolver Libro por ISBN
```bash
curl -X POST http://localhost:8080/api/libros/devolver \
  -H "Content-Type: application/json" \
  -d '{
    "isbn": "978-84-376-0494-7"
  }'
```

## 7. Verificar Estado de la Aplicación (GET)

```bash
curl -X GET http://localhost:8080/actuator/health
```

---

## Secuencia de Pruebas Recomendada

1. **Crear varios libros** - Ejecuta los 4 curls de creación
2. **Listar todos los libros** - Verifica que se crearon correctamente
3. **Buscar por título y autor** - Prueba las funcionalidades de búsqueda
4. **Prestar libros** - Cambia el estado a PRESTADO
5. **Listar nuevamente** - Verifica que el estado cambió
6. **Devolver libros** - Cambia el estado a DISPONIBLE
7. **Listar una vez más** - Confirma que todo funciona

## Códigos de Respuesta HTTP

- **200 OK**: Operación exitosa
- **201 Created**: Libro creado exitosamente
- **400 Bad Request**: Error en los datos enviados
- **404 Not Found**: Recurso no encontrado
- **500 Internal Server Error**: Error interno del servidor

## Patrones de Diseño en Acción

Durante las pruebas, estarás viendo en acción:

1. **Singleton**: DatabaseConnection
2. **Builder**: LibroBuilder al crear libros
3. **Factory Method**: LibroFactory y ValidatorFactory
4. **Abstract Factory**: FormatoFactory
5. **Strategy**: SearchStrategy al buscar
6. **Observer**: NotificationService al prestar/devolver
7. **Decorator**: ValidationDecorator
8. **Chain of Responsibility**: Validation chains
9. **Adapter**: RepositoryAdapter

¡Disfruta probando el sistema de biblioteca!
