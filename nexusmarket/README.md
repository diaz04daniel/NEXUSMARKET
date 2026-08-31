# NexusMarket — Modelo Conceptual de Clases

Modelo de dominio (esquema de clases) derivado de la *Especificación Funcional del Negocio – NexusMarket*.

> **Alcance de este modelo:** es un **modelo conceptual / de dominio**. Describe **clases y sus atributos**, **no incluye métodos** (por indicación del ejercicio) ni detalles de implementación, base de datos, interfaces o tecnología (por indicación de la sección 3.2 de la especificación).

## Contenido del repositorio

| Archivo | Descripción |
|---|---|
| `README.md` | Visión general, diagrama de clases y catálogo de enumeraciones. |
| [`docs/Modelo-de-Clases.md`](docs/Modelo-de-Clases.md) | Documentación detallada, clase por clase, con sus atributos y relaciones. |
| [`docs/Decisiones-de-Diseno.md`](docs/Decisiones-de-Diseno.md) | Justificación de cada decisión de modelado ("por qué se creó cada clase"). |

## Convenciones

- Los **nombres de clase** usan solo caracteres ASCII (`Envio`, `Devolucion`, `OperadorLogistico`) para ser compatibles con herramientas de modelado; en el texto se usa la ortografía correcta en español.
- En las tablas de atributos, la columna **Origen** indica si el atributo proviene directamente de la especificación (`Especificación`) o si fue **inferido** por necesidad del modelo.
- Notación de multiplicidad UML: `1` (uno), `0..*` (cero o varios), `1..*` (uno o varios), `0..1` (opcional).

## Diagrama de clases

```mermaid
classDiagram
    direction TB

    %% ---------- Identidad ----------
    class Usuario {
        <<abstract>>
        +Identificador id
        +String nombreCompleto
        +String correoElectronico
        +String documentoIdentidad
        +RolUsuario rol
        +EstadoUsuario estado
    }
    class Comprador {
        +EstadoComercial estadoComercial
    }
    class Vendedor {
        +String nombreComercial
        +EstadoVendedor estado
    }
    class OperadorLogistico {
        +List~Bodega~ bodegasAsignadas
    }

    Usuario <|-- Comprador
    Usuario <|-- Vendedor
    Usuario <|-- OperadorLogistico

    class Direccion {
        +Identificador id
        +String detalle
        +Boolean esPrincipal
    }
    Comprador "1" *-- "1..*" Direccion

    %% ---------- Catálogo ----------
    class Producto {
        <<abstract>>
        +Identificador id
        +String nombre
        +String descripcion
        +Decimal precioBase
        +EstadoProducto estado
    }
    class ProductoFisico
    class ProductoDigital
    Producto <|-- ProductoFisico
    Producto <|-- ProductoDigital

    class Variante {
        +Identificador id
        +String color
        +String talla
        +String modelo
    }
    Producto "1" *-- "0..*" Variante
    Vendedor "1" --> "0..*" Producto : registra

    %% ---------- Almacenamiento e inventario ----------
    class Bodega {
        +Identificador id
        +String nombre
        +TipoBodega tipo
        +String ubicacion
    }
    Vendedor "1" --> "1..*" Bodega : posee

    class Inventario {
        +Identificador id
        +Entero cantidadDisponible
        +Entero cantidadReservada
        +EstadoInventario estado
    }
    Producto "1" --> "0..*" Inventario
    Bodega "1" --> "0..*" Inventario

    class MovimientoInventario {
        +Identificador id
        +TipoMovimiento tipo
        +Entero cantidad
        +Fecha fecha
    }
    Inventario "1" *-- "0..*" MovimientoInventario

    %% ---------- Compra ----------
    class Carrito {
        +Identificador id
        +EstadoCarrito estado
    }
    class ItemCarrito {
        +Entero cantidad
    }
    Comprador "1" --> "1" Carrito
    Carrito "1" *-- "0..*" ItemCarrito
    ItemCarrito "0..*" --> "1" Producto

    class Pedido {
        +Identificador id
        +Fecha fecha
        +EstadoPedido estado
        +Decimal total
    }
    class LineaPedido {
        +Entero cantidad
        +Decimal precioUnitario
        +Decimal subtotal
    }
    Comprador "1" --> "0..*" Pedido
    Pedido "1" *-- "1..*" LineaPedido
    LineaPedido "0..*" --> "1" Producto
    Carrito ..> Pedido : genera

    %% ---------- Transacción y posventa ----------
    class Factura {
        +Identificador id
        +Fecha fecha
        +Decimal total
    }
    Pedido "1" --> "1" Factura

    class Envio {
        +Identificador id
        +EstadoEnvio estado
        +String direccionEntrega
        +Fecha fechaDespacho
    }
    Pedido "1" --> "0..1" Envio
    OperadorLogistico "1" --> "0..*" Envio : gestiona

    class Devolucion {
        +Identificador id
        +String motivo
        +Fecha fecha
        +EstadoDevolucion estado
    }
    Pedido "1" --> "0..*" Devolucion

    class Reembolso {
        +Identificador id
        +Decimal monto
        +Fecha fecha
        +EstadoReembolso estado
    }
    Devolucion "1" --> "0..1" Reembolso
```

> GitHub renderiza los bloques ` ```mermaid ` automáticamente, así que el diagrama se verá como imagen en la página del repositorio.

> **Nota sobre los roles:** solo se crean subclases de `Usuario` para los roles que **añaden atributos o relaciones propias** (`Comprador`, `Vendedor`, `OperadorLogistico`). Los roles `Administrador` y `Supervisor` no aportan datos adicionales, así que **no son clases**: son valores del atributo `rol` (enum `RolUsuario`). Esto evita subclases vacías. La justificación completa está en [`docs/Decisiones-de-Diseno.md`](docs/Decisiones-de-Diseno.md).

## Catálogo de enumeraciones

Los "estados" y "tipos" de la especificación se modelan como **enumeraciones** (conjuntos cerrados de valores), no como texto libre.

| Enumeración | Valores | Fuente |
|---|---|---|
| `RolUsuario` | Comprador, Vendedor, OperadorLogistico, Administrador, Supervisor | Especificación (sección 5) |
| `EstadoUsuario` | Activo, Bloqueado, … | Especificación (Dominio 1) |
| `EstadoComercial` | Habilitado, Restringido | Inferido a partir de "Estado comercial" |
| `EstadoVendedor` | Activo, Inactivo | Inferido |
| `TipoBodega` | Marketplace, Vendedor | Especificación (Dominio 4) |
| `EstadoProducto` | Publicado, Suspendido, Descontinuado | Especificación (Dominio 5) |
| `EstadoInventario` | Disponible, Dañado, … | Especificación (Validaciones críticas) |
| `TipoMovimiento` | Ingreso, Reserva, SalidaPorVenta, Ajuste, Devolucion | Especificación (Dominio 6) |
| `EstadoCarrito` | Activo, Convertido, Abandonado | Inferido |
| `EstadoPedido` | PendientePago, Pagado, Despachado, Finalizado | Especificación (Dominio 7) |
| `EstadoEnvio` | EnPreparacion, Despachado, EnTransito, Entregado | Inferido a partir de "empaque, despacho, transporte" |
| `EstadoDevolucion` | Solicitada, Aprobada, Rechazada, Completada | Inferido |
| `EstadoReembolso` | Pendiente, Procesado, Rechazado | Inferido |

## Restricciones globales reflejadas en el modelo

Aunque el modelo no incluye métodos, estas reglas de negocio quedan documentadas como **invariantes** que la futura implementación deberá garantizar:

- **RG-01 / RG-02:** cada `Usuario` tiene exactamente un rol → modelado con herencia disjunta.
- **Unicidad:** `correoElectronico` y `documentoIdentidad` son únicos en toda la plataforma.
- **Inventario no negativo:** `Inventario.cantidadDisponible >= 0` siempre.
- **Reserva válida:** no se puede reservar inventario inexistente o en estado `Dañado`.
- **Pedido inmutable:** un `Pedido` en estado `Finalizado` no puede modificarse.
