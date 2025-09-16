# Sistema de Gestión de Biblioteca - Arquitectura Hexagonal

Este proyecto implementa un sistema de gestión de biblioteca utilizando **Arquitectura Hexagonal** y todos los patrones de diseño solicitados, desarrollado en **Java 21** con base de datos **H2** en memoria.

## 🏗️ Arquitectura Hexagonal

La aplicación está estructurada en tres capas principales:

### **1. Capa de Dominio (Domain)**
- **Entidades**: `Libro`, `TipoLibro`, `FormatoLibro`, `EstadoLibro`
- **Value Objects**: Enums para tipos y estados
- **Puertos (Interfaces)**: `LibroRepository`, `NotificationService`, `LibroObserver`
- **Servicios de Dominio**: Validadores, estrategias de búsqueda

### **2. Capa de Aplicación (Application)**
- **Casos de Uso**: 
  - `AgregarLibroUseCase`
  - `BuscarLibrosUseCase`
  - `ListarLibrosUseCase` 
  - `PrestarLibroUseCase`
  - `DevolverLibroUseCase`

### **3. Capa de Infraestructura (Infrastructure)**
- **Adaptadores**: Implementaciones concretas de los puertos
- **Persistencia**: `H2LibroRepository`, `DatabaseConnection`
- **Servicios Externos**: `NotificationServiceImpl`

## 🎨 Patrones de Diseño Implementados

### **1. Singleton**
- **Clase**: `DatabaseConnection`
- **Propósito**: Asegurar una única instancia de conexión a la base de datos H2
- **Ubicación**: `infrastructure/persistence/DatabaseConnection.java`

### **2. Builder**
- **Clase**: `LibroBuilder`
- **Propósito**: Construir objetos `Libro` de manera flexible y legible
- **Ubicación**: `domain/model/LibroBuilder.java`

### **3. Factory Method**
- **Clases**: `LibroFactory`, `FiccionFactory`, `NoFiccionFactory`
- **Propósito**: Crear diferentes tipos de libros (Ficción/No Ficción)
- **Ubicación**: `infrastructure/adapter/`

### **4. Abstract Factory**
- **Clases**: `AbstractLibroFactory`, `LibroFisicoFactory`, `LibroDigitalFactory`
- **Propósito**: Crear familias de libros por formato (Físico/Digital)
- **Ubicación**: `infrastructure/adapter/`

### **5. Strategy**
- **Clases**: `SearchStrategy`, `SearchByTitleStrategy`, `SearchByAuthorStrategy`
- **Propósito**: Diferentes estrategias de búsqueda de libros
- **Ubicación**: `domain/service/`

### **6. Observer**
- **Clases**: `LibroObserver`, `PrestamoObserver`, `NotificationService`
- **Propósito**: Notificar cambios en el estado de los libros
- **Ubicación**: `domain/port/` y `infrastructure/adapter/`

### **7. Decorator**
- **Clases**: `ILibro`, `LibroAdapter`, `PrestamoDecorator`
- **Propósito**: Añadir funcionalidad de préstamo sin modificar la clase `Libro`
- **Ubicación**: `domain/model/`

### **8. Chain of Responsibility**
- **Clases**: `LibroValidator`, `TituloValidator`, `AutorValidator`
- **Propósito**: Validar datos de libros en cadena
- **Ubicación**: `domain/service/`

### **9. Adapter**
- **Clases**: `LegacyLibro`, `LegacyLibroAdapter`
- **Propósito**: Integrar sistemas legacy con interfaz incompatible
- **Ubicación**: `infrastructure/adapter/`

## 🚀 Requisitos y Dependencias

- **Java 21** (con preview features habilitadas)
- **Maven 3.9+**
- **H2 Database** (en memoria)
- **JUnit 5** (para testing)

## 📦 Estructura del Proyecto

```
biblioteca-hexagonal/
├── src/main/java/com/biblioteca/
│   ├── domain/
│   │   ├── model/          # Entidades y Value Objects
│   │   ├── port/           # Interfaces (Puertos)
│   │   └── service/        # Servicios de Dominio
│   ├── application/
│   │   └── usecase/        # Casos de Uso
│   ├── infrastructure/
│   │   ├── adapter/        # Adaptadores y Factories
│   │   └── persistence/    # Repositorios concretos
│   └── Main.java           # Clase principal
├── src/main/resources/
├── pom.xml
└── README.md
```

## 🏃‍♂️ Cómo Ejecutar

### **1. Compilar el proyecto**
```bash
mvn clean compile
```

### **2. Ejecutar la aplicación**
```bash
mvn exec:java -Dexec.mainClass="com.biblioteca.Main"
```

### **3. Ejecutar tests**
```bash
mvn test
```

### **4. Crear JAR ejecutable**
```bash
mvn clean package
java --enable-preview -jar target/biblioteca-hexagonal-1.0.0.jar
```

## 🎯 Funcionalidades Demostradas

La clase `Main.java` demuestra:

1. **Agregar libros** con validaciones (Builder + Chain of Responsibility)
2. **Crear libros** usando Factory Method y Abstract Factory
3. **Buscar libros** con diferentes estrategias (Strategy)
4. **Prestar y devolver libros** con notificaciones (Decorator + Observer)
5. **Integrar sistemas legacy** (Adapter)
6. **Listar todos los libros**

## 🔍 Principios SOLID Aplicados

- **SRP**: Cada clase tiene una única responsabilidad
- **OCP**: Extensible sin modificar código existente (Strategy, Factory)
- **LSP**: Los subtipos son sustituibles (interfaces y herencia)
- **ISP**: Interfaces específicas y cohesivas
- **DIP**: Dependencias hacia abstracciones (puertos/interfaces)

## 💾 Base de Datos

La aplicación utiliza **H2** en memoria con:
- URL: `jdbc:h2:mem:biblioteca`
- Usuario: `sa`
- Password: `biblioteca123`
- Tabla: `libros` (creada automáticamente)

## 📝 Clean Code

El código implementa principios de Clean Code:
- Nombres descriptivos
- Métodos pequeños y enfocados
- Manejo adecuado de excepciones
- Separación de responsabilidades
- Documentación con JavaDoc

## 🧪 Testing

El proyecto incluye configuración para:
- **JUnit 5** para pruebas unitarias
- **Maven Surefire** para ejecución de tests
- Cobertura de casos de uso principales

---

**Desarrollado por:** Sistema de Biblioteca Hexagonal  
**Versión:** 1.0.0  
**Java:** 21 (Preview Features)
