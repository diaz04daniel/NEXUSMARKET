# Decisiones de Diseño — NexusMarket

Este documento explica **por qué** se tomó cada decisión de modelado a partir de la especificación funcional. La idea es que puedas defender el modelo: para cada clase o relación importante se indica qué pista del documento la justifica y qué alternativa se descartó.

---

## 1. Método general que se siguió

Para pasar del documento al diagrama se aplicó la técnica clásica de **análisis sustantivo/verbal**:

1. Se subrayaron los **sustantivos** relevantes del documento (usuario, vendedor, bodega, producto, inventario, pedido, factura…). Cada sustantivo que representa "algo que el sistema debe recordar" se convirtió en **candidato a clase**.
2. Se subrayaron los **adjetivos y datos** de cada sustantivo (nombre, correo, estado…). Esos se convirtieron en **atributos**.
3. Se subrayaron los **verbos** que conectan sustantivos (el vendedor *registra* productos, el pedido *tiene* factura…). Esos se convirtieron en **relaciones**.

Un candidato a clase se descarta si es solo un dato simple de otra clase (por ejemplo "correo electrónico" es un atributo de Usuario, no una clase).

---

## 2. ¿Por qué `Usuario` es una clase (y por qué abstracta)?

**Decisión:** `Usuario` se definió como clase base **abstracta**.

**Justificación:** el Dominio 1 dedica una sección entera y una tabla de atributos a los usuarios ("base de autenticación e identificación"). Eso confirma que es información que el sistema debe administrar → es una clase. Se marcó como **abstracta** porque la sección 5 dice que "cada participante desempeña un único rol": nunca existe un usuario "sin tipo"; siempre es un comprador, vendedor, etc. Una clase abstracta es precisamente aquella que no se instancia directamente.

---

## 3. ¿Por qué los roles se modelaron con **herencia** y no con un atributo?

**Decisión:** `Comprador`, `Vendedor`, `OperadorLogistico`, `Administrador` y `Supervisor` son **subclases** de `Usuario` (generalización/especialización).

**Justificación:**
- La regla **RG-02** dice que "cada usuario tendrá un único rol". En modelado esto es una **especialización disjunta**: un usuario pertenece a una y solo una subclase.
- Los roles **no comparten los mismos datos ni las mismas reglas**: el Comprador tiene direcciones y estado comercial (Dominio 2); el Vendedor es incorporado por el Administrador y administra productos (Dominio 3). Cuando las subclases tienen atributos o comportamientos propios, la herencia es la representación natural.
- La **matriz de responsabilidades** (sección 12) asigna procesos distintos a cada rol. Modelarlos como clases separadas permite reflejar esa matriz.

**Alternativa descartada:** tener una sola clase `Usuario` con un atributo `rol` de tipo enumeración. Es más simple, pero obligaría a que Comprador y Vendedor guardaran sus atributos específicos (direcciones, etc.) en la misma clase, dejándolos vacíos para los demás roles. Se descartó por esa mezcla de responsabilidades. (En el README el atributo `rol` se conserva de todos modos porque el documento lo pide explícitamente y sirve como discriminador de la herencia.)

---

## 4. ¿Por qué `Direccion` es una clase separada?

**Decisión:** las direcciones del comprador se extrajeron a una clase `Direccion`.

**Justificación:** el Dominio 2 distingue "Dirección principal" (obligatoria) y "Direcciones adicionales" (opcionales, en plural). Un atributo que puede tener **varios valores** (multivaluado) no debe representarse como un simple campo de texto: se modela como una clase relacionada con multiplicidad `1..*`. El indicador `esPrincipal` distingue la dirección principal de las secundarias.

---

## 5. ¿Por qué `Producto` es abstracta con `ProductoFisico` y `ProductoDigital`?

**Decisión:** `Producto` es abstracta y se especializa en físico y digital.

**Justificación:** el Dominio 5 dice literalmente que el catálogo "diferencia entre productos físicos (requieren inventario y despacho) y productos digitales (entrega inmediata tras pago)". Esa es una **diferencia de comportamiento**, no solo un dato: un producto digital nunca participa en inventario ni genera un envío. Cuando dos variantes de un concepto se comportan distinto, se modelan como subclases.

**Alternativa descartada:** un atributo `tipoProducto` (Físico/Digital). Es válido y más simple, pero no captura tan bien que el flujo de inventario/envío solo aplica a uno de los dos tipos. Se dejó constancia de esta alternativa por si el profesor prefiere el enfoque más simple.

---

## 6. ¿Por qué `Variante` es una clase?

**Decisión:** las variantes se modelaron como clase `Variante` relacionada con `Producto`.

**Justificación:** en el Dominio 5, el atributo "Variantes" es de tipo **Lista** (color, talla, modelo). Igual que con las direcciones, un atributo que es una lista de elementos con su propia estructura se convierte en una clase con multiplicidad `0..*`.

---

## 7. ¿Por qué `Inventario` es una clase asociativa?

**Decisión:** `Inventario` es una clase que vincula `Producto` y `Bodega`.

**Justificación:** el Dominio 6 dice que el inventario "debe estar vinculado obligatoriamente a un producto y una bodega específica". Cuando la relación entre dos clases (Producto ↔ Bodega) necesita **guardar datos propios** (la cantidad disponible, el estado), esa relación se convierte en una **clase asociativa**. La restricción "no se permiten existencias negativas" se documenta como invariante `cantidadDisponible >= 0`.

---

## 8. ¿Por qué existe `MovimientoInventario`?

**Decisión:** se creó una clase aparte para los movimientos.

**Justificación:** el Dominio 6 enumera explícitamente los movimientos: Ingreso, Reserva, Salida por venta, Ajuste y Devolución. Cada movimiento es un hecho con su propio tipo, cantidad y fecha, y el negocio necesita **trazabilidad** ("garantizando trazabilidad", introducción). Un historial de eventos se modela como una clase con multiplicidad `0..*` respecto al inventario, no como un atributo.

---

## 9. ¿Por qué `Carrito` es una clase separada de `Pedido`? (la decisión más delicada)

**Decisión:** `Carrito` se modeló como clase independiente que, al confirmarse, **genera** un `Pedido`.

**Justificación:** el documento presenta una ligera ambigüedad: por un lado `Carrito` aparece como el **primer estado** del ciclo de vida del pedido (Dominio 7); por otro, "Gestión del carrito de compras" es un **objetivo (OBJ-07) y un proceso** independiente, distinto de "Gestión de pedidos". Se optó por tratarlo como clase separada porque:
- Tiene un propósito distinto: el carrito es una **selección provisional y editable**, sin compromiso comercial; el pedido es un **compromiso formal** (Dominio 7).
- El flujo general (sección 6.1) los separa: "el comprador selecciona productos mediante el carrito **y confirma el pedido**".

Por eso, en el modelo el ciclo de vida de `EstadoPedido` empieza en `PendientePago` (el estado "Carrito" del documento se interpreta como la fase previa, que vive en la clase `Carrito`).

**Alternativa descartada:** tratar "Carrito" como el primer estado del `Pedido` y no crear una clase aparte. Es defendible y más fiel al listado de estados, pero mezcla en una sola clase dos conceptos con reglas distintas (uno editable, otro inmutable). Se documenta para que puedas elegir según lo que pida tu profesor.

---

## 10. ¿Por qué `ItemCarrito` y `LineaPedido`?

**Decisión:** se crearon clases intermedias para el detalle del carrito y del pedido.

**Justificación:** un carrito o un pedido contiene **varios productos, cada uno con una cantidad**. Esta es una relación "muchos a muchos" con un dato propio (la cantidad, y en el pedido también el precio). Ese patrón se resuelve con una **clase asociativa** (`ItemCarrito`, `LineaPedido`). En `LineaPedido` el `precioUnitario` se "congela" al momento de comprar, para que un cambio de precio futuro no altere pedidos ya realizados: esto apoya la regla de que "un pedido finalizado no podrá ser modificado".

---

## 11. ¿Por qué `Factura`, `Envio`, `Devolucion` y `Reembolso` son clases distintas?

**Decisión:** cada uno es su propia clase asociada al pedido.

**Justificación:** cada uno corresponde a un **objetivo independiente** del sistema (OBJ-09 facturación, OBJ-10 logística, OBJ-11 devoluciones y reembolsos) y tiene su **propio ciclo de vida** y sus propios datos. Además se respetan estas relaciones del negocio:
- `Envio` solo aplica a pedidos con productos **físicos** (Dominio 5 / componente "Envíos").
- `Reembolso` depende de una `Devolucion` previa (primero se devuelve, luego se reembolsa), por eso `Reembolso` cuelga de `Devolucion` y no directamente del pedido.

---

## 12. ¿Por qué los estados y tipos son **enumeraciones**?

**Decisión:** `EstadoUsuario`, `EstadoProducto`, `EstadoPedido`, `TipoBodega`, `TipoMovimiento`, etc. se modelaron como enumeraciones.

**Justificación:** el documento define estos valores como **catálogos cerrados** ("Estado: Activo, Bloqueado…", "Estado: Publicado, Suspendido, Descontinuado", "Físico o Digital"). Una enumeración garantiza que solo se usen los valores válidos y evita errores de texto libre. La propia tabla del Dominio 1 lo indica con la restricción "Catálogo definido".

---

## 13. Atributos inferidos vs. explícitos

**Decisión:** se marcaron todos los atributos como `Especificación` o `Inferido`.

**Justificación:** el documento es una especificación **de negocio**, no técnica, así que muchos datos operativos (fechas, identificadores internos, precios, totales) no aparecen literalmente pero son necesarios para que el modelo funcione. Marcarlos con honestidad permite distinguir lo que exige el cliente de lo que propone el analista, algo que un evaluador valora. Se procuró **no inventar** atributos que no tuvieran respaldo lógico en el flujo del negocio.

---

## 14. ¿Qué se dejó deliberadamente fuera?

- **Métodos:** por indicación del ejercicio, este es un modelo estructural (solo atributos). El comportamiento se añadirá en una etapa posterior.
- **Interfaces, pantallas, base de datos, autenticación técnica y arquitectura:** la sección 3.2 los declara **fuera del alcance**, así que no se modelaron.
- **Roles sin atributos propios (`Administrador`, `Supervisor`, `OperadorLogistico`):** se conservan como clases por coherencia con la regla de rol único y la matriz de responsabilidades, aunque hoy solo heredan de `Usuario`.

---

## 15. Trazabilidad: cómo el modelo cubre los objetivos

| Objetivo | Clase(s) que lo cubren |
|---|---|
| OBJ-01 Usuarios | `Usuario` |
| OBJ-02 Vendedores | `Vendedor` |
| OBJ-03 Compradores | `Comprador` |
| OBJ-04 Bodegas | `Bodega` |
| OBJ-05 Catálogo | `Producto`, `Variante` |
| OBJ-06 Inventario | `Inventario`, `MovimientoInventario` |
| OBJ-07 Carrito | `Carrito`, `ItemCarrito` |
| OBJ-08 Pedidos | `Pedido`, `LineaPedido` |
| OBJ-09 Facturación | `Factura` |
| OBJ-10 Logística | `Envio` |
| OBJ-11 Devoluciones y reembolsos | `Devolucion`, `Reembolso` |
| OBJ-12 Consulta administrativa | Cubierto por el rol `Supervisor` (solo lectura) sobre todo el modelo |

Esta tabla demuestra que **cada objetivo funcional del documento tiene al menos una clase que lo soporta**, lo cual es un buen argumento de completitud cuando defiendas el trabajo.
