# Sistema de Ventas

API REST desarrollada con Spring Boot para la gestión de ventas de una empresa, 
permitiendo administrar clientes, productos, compras y el detalle de cada compra.

## 🚀 Funcionalidades

- **Clientes**: registro y listado de clientes.
- **Productos**: registro y listado de productos (nombre, precio, stock, descripción).
- **Compras**: registro de compras asociadas a un cliente.
- **Detalle de compra**: registro de los productos y cantidades incluidos en cada compra.

## 🛠️ Tecnologías utilizadas

- Java 17
- Spring Boot
- Spring Data JPA
- Base de datos H2 (en memoria)
- Maven
- Lombok

## 📂 Estructura del proyecto

```
src/main/java/com/example/SistemaVentas/
├── Controller/   # Endpoints REST
├── Entity/       # Entidades (Cliente, Producto, Compra, DetalleCompra)
├── Repository/   # Acceso a datos (JPA)
└── Service/      # Lógica de negocio
```

## 📖 Endpoints principales

| Método | Endpoint            | Descripción                  |
|--------|----------------------|-------------------------------|
| GET    | `/clientes/listar`   | Lista todos los clientes      |
| POST   | `/clientes/guardar`  | Registra un nuevo cliente     |
| GET    | `/productos/listar`  | Lista todos los productos     |
| POST   | `/productos/guardar` | Registra un nuevo producto    |
| GET    | `/compras/listar`    | Lista todas las compras       |
| POST   | `/compras/guardar`   | Registra una nueva compra     |
| GET    | `/detalles/listar`   | Lista los detalles de compra  |
| POST   | `/detalles/guardar`  | Registra un detalle de compra |

## ⚙️ Cómo ejecutar el proyecto

1. Clona el repositorio:
   ```bash
   git clone https://github.com/Anderson-pro30/SistemaVentas.git
   ```
2. Entra a la carpeta del proyecto y ejecuta con Maven:
   ```bash
   ./mvnw spring-boot:run
   ```
3. La aplicación quedará disponible en `http://localhost:8080`

## 👤 Autor

Anderson Palomino — [GitHub](https://github.com/Anderson-pro30)
