# RPG Inventory API

Pequeña API REST para gestionar objetos de un inventario RPG (espadas, escudos, etc.) desarrollada con Java, Spring Boot y H2.

Este repositorio muestra conocimientos en backend mediante:
- Arquitectura en capas (controller, service, repository)
- CRUD completo
- Uso de JPA e H2
- Datos iniciales cargados mediante data.sql
- Código claro y fácil de extender

## Tecnologías utilizadas

- Java 18
- Spring Boot 3
- Spring Web
- Spring Data JPA
- H2 Database
- Maven Wrapper

## Modelo de dominio

```java
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

private String name;
private String type;
private String rarity;
private int power;
```

## Cómo ejecutar el proyecto

### Requisitos
- JDK 17 o superior (probado con Java 18)
- No es necesario instalar Maven, el proyecto incluye mvnw

### Iniciar la API

Windows:
mvnw spring-boot:run

Linux / macOS:
./mvnw spring-boot:run

La API arrancará en:
http://localhost:8080

## Endpoints disponibles

| Método | Endpoint      | Descripción               |
|--------|---------------|---------------------------|
| GET    | /items        | Obtener todos los items   |
| GET    | /items/{id}   | Obtener un item por ID    |
| POST   | /items        | Crear un item nuevo       |
| PUT    | /items/{id}   | Actualizar un item        |
| DELETE | /items/{id}   | Eliminar un item          |

## Datos de ejemplo incluidos

INSERT INTO ITEM (name, type, rarity, power) VALUES
('Excalibur', 'sword', 'legendary', 120),
('Emma', 'sword', 'epic', 95),
('Hylian Shield', 'shield', 'rare', 60),
('Dragon Shield', 'shield', 'normal', 45);

## Ejemplo de respuesta - GET /items

[
  {
    "id": 1,
    "name": "Excalibur",
    "type": "sword",
    "rarity": "legendary",
    "power": 120
  },
  {
    "id": 2,
    "name": "Emma",
    "type": "sword",
    "rarity": "epic",
    "power": 95
  }
]

## Ejemplos de uso

Crear un item:
curl -X POST http://localhost:8080/items   -H "Content-Type: application/json"   -d '{ "name": "Dark Katana", "type": "sword", "rarity": "epic", "power": 110 }'

Actualizar un item:
curl -X PUT http://localhost:8080/items/1   -H "Content-Type: application/json"   -d '{ "name": "Excalibur Reforged", "type": "sword", "rarity": "legendary", "power": 140 }'

Eliminar un item:
curl -X DELETE http://localhost:8080/items/1

## Notas de diseño

- Arquitectura clara: controller para la API REST, service para la lógica, repository para el acceso a datos.
- Base de datos en memoria H2 ideal para prototipos y pruebas.
- data.sql permite arrancar con datos desde el inicio.
