# Documentación de Clases — NexusMarket

Documentación detallada del modelo conceptual. Cada clase incluye su **propósito**, su **tabla de atributos** y sus **relaciones**. No se incluyen métodos (por indicación del ejercicio).

**Leyenda de la columna Origen:**
- `Especificación` → el atributo aparece explícitamente en el documento funcional.
- `Inferido` → el atributo no está en el documento, pero es necesario para que el modelo sea coherente.

---

## Subsistema 1 · Identidad y Usuarios

### Clase `Usuario` *(abstracta)*

**Propósito:** representa a cualquier persona autorizada para interactuar con el sistema. Es la base de identificación y autenticación del Marketplace (Dominio 1). Es **abstracta** porque nunca existe un "usuario genérico": siempre es un Comprador, Vendedor, Operador, Administrador o Supervisor.

| Atributo | Descripción | Obligatorio | Restricción / Tipo | Origen |
|---|---|---|---|---|
| `id` | Identifica de forma única al usuario. | Sí | Único | Especificación |
| `nombreCompleto` | Nombre oficial del usuario. | Sí | No vacío | Especificación |
| `correoElectronico` | Medio principal de acceso y comunicación. | Sí | Único | Especificación |
| `documentoIdentidad` | Documento legal de identificación. | Sí | Único | Especificación (Validaciones críticas) |
| `rol` | Define responsabilidades y permisos. | Sí | Un único rol por usuario | Especificación |
| `estado` | Condición operativa. | Sí | Enum `EstadoUsuario` | Especificación |

**Relaciones:** es la superclase de `Comprador`, `Vendedor` y `OperadorLogistico`. Los roles `Administrador` y `Supervisor` no son subclases: se representan como valores del atributo `rol` (ver más abajo).

---

### Clase `Comprador`

**Propósito:** usuario que adquiere productos publicados (Dominio 2). Nunca administra información de otros compradores ni inventarios.

| Atributo | Descripción | Obligatorio | Restricción / Tipo | Origen |
|---|---|---|---|---|
| `estadoComercial` | Condición del comprador para poder comprar. | Sí | Enum `EstadoComercial` | Especificación |

**Relaciones:** hereda de `Usuario`; tiene `1..*` `Direccion`; posee `1` `Carrito`; realiza `0..*` `Pedido`.

---

### Clase `Vendedor`

**Propósito:** responsable de registrar y administrar sus productos (Dominio 3). **No puede auto-registrarse**: es incorporado por el Administrador.

| Atributo | Descripción | Obligatorio | Restricción / Tipo | Origen |
|---|---|---|---|---|
| `nombreComercial` | Nombre con el que opera el vendedor. | Sí | No vacío | Inferido |
| `estado` | Condición operativa del vendedor. | Sí | Enum `EstadoVendedor` | Inferido |

**Relaciones:** hereda de `Usuario`; registra `0..*` `Producto`; posee `1..*` `Bodega`.

---

### Clase `OperadorLogistico`

**Propósito:** encargado de la operación física de bodegas y despachos; gestiona los envíos (sección 5). Es subclase de `Usuario` porque **añade una relación propia**: las bodegas que tiene asignadas.

| Atributo | Descripción | Obligatorio | Restricción / Tipo | Origen |
|---|---|---|---|---|
| `bodegasAsignadas` | Bodegas bajo su responsabilidad. | No | Lista de `Bodega` | Inferido |

**Relaciones:** hereda de `Usuario`; tiene asignadas `0..*` `Bodega`; gestiona `0..*` `Envio`.

---

### Roles sin clase propia: `Administrador` y `Supervisor`

**Propósito:**
- `Administrador`: responsable de la incorporación de vendedores y bodegas.
- `Supervisor`: perfil de consulta y seguimiento operativo (solo lectura).

Estos dos roles **no se modelan como clases**. La especificación no les asigna ningún atributo ni relación que no tenga ya `Usuario`, así que crear una subclase para ellos daría una **subclase vacía** (sin nada que heredar de más). En su lugar se representan como **valores del atributo `rol`** (enum `RolUsuario`): un usuario con `rol = Administrador` o `rol = Supervisor` es simplemente una instancia de `Usuario`. El sistema los distingue por ese campo, no por su tipo de clase. La regla RG-02 ("un único rol por usuario") se mantiene igual.

Regla aplicada: *se crea subclase solo cuando el rol aporta atributos o relaciones propias* — cumplen `Comprador`, `Vendedor` y `OperadorLogistico`; no lo hacen `Administrador` ni `Supervisor`.

---

### Clase `Direccion`

**Propósito:** ubicación de entrega de un comprador. Se extrae como clase propia porque un comprador tiene una dirección principal **y** varias adicionales (atributo multivaluado).

| Atributo | Descripción | Obligatorio | Restricción / Tipo | Origen |
|---|---|---|---|---|
| `id` | Identificador de la dirección. | Sí | Único | Inferido |
| `detalle` | Texto de la ubicación (calle, ciudad, etc.). | Sí | No vacío | Especificación |
| `esPrincipal` | Indica si es la dirección principal. | Sí | Booleano; solo una principal por comprador | Especificación |

**Relaciones:** pertenece a `1` `Comprador`.

---

## Subsistema 2 · Catálogo de Productos

### Clase `Producto` *(abstracta)*

**Propósito:** bien ofrecido en el catálogo (Dominio 5). Es **abstracta** porque todo producto es físico o digital, y cada tipo se comporta distinto.

| Atributo | Descripción | Obligatorio | Restricción / Tipo | Origen |
|---|---|---|---|---|
| `id` | Identificador del producto. | Sí | Único | Inferido |
| `nombre` | Nombre comercial del producto. | Sí | No vacío | Inferido |
| `descripcion` | Descripción del producto. | No | — | Inferido |
| `precioBase` | Precio de referencia. | Sí | ≥ 0 | Inferido |
| `estado` | Situación en el catálogo. | Sí | Enum `EstadoProducto` (Publicado, Suspendido, Descontinuado) | Especificación |

**Relaciones:** superclase de `ProductoFisico` y `ProductoDigital`; tiene `0..*` `Variante`; es registrado por `1` `Vendedor`.

---

### Clases `ProductoFisico` y `ProductoDigital`

**Propósito:**
- `ProductoFisico`: requiere inventario y despacho. Participa en inventario y envíos.
- `ProductoDigital`: entrega inmediata tras el pago. No requiere inventario físico ni envío.

Cada subclase tiene un atributo propio que la distingue (igual criterio que con los roles: se crea subclase solo cuando aporta algo).

| Clase | Atributo | Descripción | Tipo | Origen |
|---|---|---|---|---|
| `ProductoFisico` | `pesoKg` | Peso del producto, necesario para logística. | Decimal | Inferido |
| `ProductoDigital` | `recursoDigital` | Enlace o archivo entregable al comprador. | String | Inferido |

**Relaciones:** heredan de `Producto`.

---

### Clase `Variante`

**Propósito:** representa una diferencia concreta de un producto (color, talla, modelo). Se extrae como clase porque en la especificación "Variantes" es una **lista**.

| Atributo | Descripción | Obligatorio | Restricción / Tipo | Origen |
|---|---|---|---|---|
| `id` | Identificador de la variante. | Sí | Único | Inferido |
| `color` | Color de la variante. | No | — | Especificación |
| `talla` | Talla de la variante. | No | — | Especificación |
| `modelo` | Modelo de la variante. | No | — | Especificación |

**Relaciones:** pertenece a `1` `Producto`.

---

## Subsistema 3 · Almacenamiento e Inventario

### Clase `Bodega`

**Propósito:** espacio físico donde se administra el inventario (Dominio 4). Se distinguen bodegas del Marketplace y bodegas de vendedores.

| Atributo | Descripción | Obligatorio | Restricción / Tipo | Origen |
|---|---|---|---|---|
| `id` | Identificador de la bodega. | Sí | Único | Inferido |
| `nombre` | Nombre de la bodega. | Sí | No vacío | Inferido |
| `tipo` | Clasificación de la bodega. | Sí | Enum `TipoBodega` (Marketplace, Vendedor) | Especificación |
| `ubicacion` | Localización física. | Sí | No vacío | Inferido |

**Relaciones:** puede pertenecer a `1` `Vendedor`; contiene `0..*` registros de `Inventario`.

---

### Clase `Inventario`

**Propósito:** existencia de un producto en una bodega específica (Dominio 6). Es una **clase asociativa**: vincula obligatoriamente un `Producto` con una `Bodega` y añade la cantidad. Nunca puede haber existencias negativas.

| Atributo | Descripción | Obligatorio | Restricción / Tipo | Origen |
|---|---|---|---|---|
| `id` | Identificador del registro de inventario. | Sí | Único | Inferido |
| `cantidadDisponible` | Unidades disponibles para venta. | Sí | ≥ 0 (nunca negativo) | Especificación |
| `cantidadReservada` | Unidades reservadas por pedidos en curso. | Sí | ≥ 0 | Inferido |
| `estado` | Estado de las existencias. | Sí | Enum `EstadoInventario` (Disponible, Dañado, …) | Especificación |

**Relaciones:** asocia `1` `Producto` con `1` `Bodega`; tiene `0..*` `MovimientoInventario`.

---

### Clase `MovimientoInventario`

**Propósito:** registra cada cambio en las existencias, aportando trazabilidad (los movimientos son un requisito explícito del Dominio 6).

| Atributo | Descripción | Obligatorio | Restricción / Tipo | Origen |
|---|---|---|---|---|
| `id` | Identificador del movimiento. | Sí | Único | Inferido |
| `tipo` | Clase de movimiento. | Sí | Enum `TipoMovimiento` (Ingreso, Reserva, SalidaPorVenta, Ajuste, Devolucion) | Especificación |
| `cantidad` | Unidades afectadas. | Sí | > 0 | Inferido |
| `fecha` | Momento del movimiento. | Sí | — | Inferido |

**Relaciones:** pertenece a `1` `Inventario`.

---

## Subsistema 4 · Compra

### Clase `Carrito`

**Propósito:** selección provisional de productos antes de confirmar la compra (Dominio 7 / OBJ-07). Es editable y no representa un compromiso comercial.

| Atributo | Descripción | Obligatorio | Restricción / Tipo | Origen |
|---|---|---|---|---|
| `id` | Identificador del carrito. | Sí | Único | Inferido |
| `estado` | Situación del carrito. | Sí | Enum `EstadoCarrito` | Inferido |

**Relaciones:** pertenece a `1` `Comprador`; contiene `0..*` `ItemCarrito`; al confirmarse **genera** un `Pedido`.

---

### Clase `ItemCarrito`

**Propósito:** línea del carrito que asocia un producto con una cantidad. Clase asociativa entre `Carrito` y `Producto`.

| Atributo | Descripción | Obligatorio | Restricción / Tipo | Origen |
|---|---|---|---|---|
| `cantidad` | Unidades del producto en el carrito. | Sí | > 0 | Inferido |

**Relaciones:** pertenece a `1` `Carrito`; referencia `1` `Producto` (y opcionalmente su `Variante`).

---

### Clase `Pedido`

**Propósito:** compromiso comercial formal; es el proceso central del sistema (Dominio 7). Un pedido finalizado no puede modificarse.

| Atributo | Descripción | Obligatorio | Restricción / Tipo | Origen |
|---|---|---|---|---|
| `id` | Identificador del pedido. | Sí | Único | Inferido |
| `fecha` | Fecha de creación del pedido. | Sí | — | Inferido |
| `estado` | Etapa del ciclo de vida. | Sí | Enum `EstadoPedido` (PendientePago, Pagado, Despachado, Finalizado) | Especificación |
| `total` | Valor total del pedido. | Sí | ≥ 0 | Inferido |

**Relaciones:** pertenece a `1` `Comprador`; contiene `1..*` `LineaPedido`; tiene `1` `Factura`; puede tener `0..1` `Envio` y `0..*` `Devolucion`.

---

### Clase `LineaPedido`

**Propósito:** detalle de un producto dentro de un pedido, con su cantidad y precio en el momento de la compra. Clase asociativa entre `Pedido` y `Producto`.

| Atributo | Descripción | Obligatorio | Restricción / Tipo | Origen |
|---|---|---|---|---|
| `cantidad` | Unidades del producto pedidas. | Sí | > 0 | Inferido |
| `precioUnitario` | Precio unitario congelado al comprar. | Sí | ≥ 0 | Inferido |
| `subtotal` | `cantidad × precioUnitario`. | Sí | ≥ 0 | Inferido |

**Relaciones:** pertenece a `1` `Pedido`; referencia `1` `Producto` (y opcionalmente su `Variante`).

---

## Subsistema 5 · Transacción y Posventa

### Clase `Factura`

**Propósito:** información comercial asociada a una venta (OBJ-09). Se genera a partir de un pedido pagado.

| Atributo | Descripción | Obligatorio | Restricción / Tipo | Origen |
|---|---|---|---|---|
| `id` | Identificador / número de factura. | Sí | Único | Inferido |
| `fecha` | Fecha de emisión. | Sí | — | Inferido |
| `total` | Monto facturado. | Sí | ≥ 0 | Inferido |

**Relaciones:** corresponde a `1` `Pedido`.

---

### Clase `Envio`

**Propósito:** proceso logístico de un pedido con productos físicos: empaque, despacho y transporte (OBJ-10). Los productos digitales no generan envío.

| Atributo | Descripción | Obligatorio | Restricción / Tipo | Origen |
|---|---|---|---|---|
| `id` | Identificador del envío. | Sí | Único | Inferido |
| `estado` | Etapa logística. | Sí | Enum `EstadoEnvio` | Inferido |
| `direccionEntrega` | Dirección de destino. | Sí | No vacío | Inferido |
| `fechaDespacho` | Fecha de salida de bodega. | No | — | Inferido |

**Relaciones:** pertenece a `1` `Pedido`; es gestionado por `1` `OperadorLogistico`.

---

### Clase `Devolucion`

**Propósito:** solicitud de retorno de un producto de un pedido (OBJ-11).

| Atributo | Descripción | Obligatorio | Restricción / Tipo | Origen |
|---|---|---|---|---|
| `id` | Identificador de la devolución. | Sí | Único | Inferido |
| `motivo` | Razón de la devolución. | Sí | No vacío | Inferido |
| `fecha` | Fecha de la solicitud. | Sí | — | Inferido |
| `estado` | Situación de la devolución. | Sí | Enum `EstadoDevolucion` | Inferido |

**Relaciones:** corresponde a `1` `Pedido`; puede generar `0..1` `Reembolso`.

---

### Clase `Reembolso`

**Propósito:** devolución de dinero asociada a una devolución aprobada (OBJ-11).

| Atributo | Descripción | Obligatorio | Restricción / Tipo | Origen |
|---|---|---|---|---|
| `id` | Identificador del reembolso. | Sí | Único | Inferido |
| `monto` | Valor reembolsado. | Sí | ≥ 0 | Inferido |
| `fecha` | Fecha del reembolso. | Sí | — | Inferido |
| `estado` | Situación del reembolso. | Sí | Enum `EstadoReembolso` | Inferido |

**Relaciones:** corresponde a `1` `Devolucion`.

---

## Resumen de relaciones

| Origen | Relación | Destino | Multiplicidad |
|---|---|---|---|
| Usuario | generalización | Comprador / Vendedor / OperadorLogistico | 1 → 3 subclases |
| OperadorLogistico | asociación | Bodega | 1 → 0..* |
| Comprador | composición | Direccion | 1 → 1..* |
| Comprador | asociación | Carrito | 1 → 1 |
| Comprador | asociación | Pedido | 1 → 0..* |
| Vendedor | asociación | Producto | 1 → 0..* |
| Vendedor | asociación | Bodega | 1 → 1..* |
| Producto | generalización | ProductoFisico / ProductoDigital | 1 → 2 subclases |
| Producto | composición | Variante | 1 → 0..* |
| Producto + Bodega | clase asociativa | Inventario | — |
| Inventario | composición | MovimientoInventario | 1 → 0..* |
| Carrito | composición | ItemCarrito | 1 → 0..* |
| Carrito | dependencia | Pedido | genera |
| Pedido | composición | LineaPedido | 1 → 1..* |
| Pedido | asociación | Factura | 1 → 1 |
| Pedido | asociación | Envio | 1 → 0..1 |
| Pedido | asociación | Devolucion | 1 → 0..* |
| OperadorLogistico | asociación | Envio | 1 → 0..* |
| Devolucion | asociación | Reembolso | 1 → 0..1 |
