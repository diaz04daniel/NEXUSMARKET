# Decisiones de diseño — NexusMarket

En este documento explico por qué armé el modelo de clases de la forma en que lo hice. La idea es dejar claro el porqué de cada decisión para poder sustentarla, ya que muchas se podían resolver de más de una manera.

---

## Cómo saqué las clases del documento

Para pasar de la especificación al diagrama me fijé en lo siguiente:

- Los **sustantivos importantes** del documento (usuario, vendedor, bodega, producto, pedido, factura…) los convertí en clases, porque son cosas de las que el sistema tiene que guardar información.
- Los **datos de cada uno** (nombre, correo, estado…) los puse como atributos.
- Los **verbos** que conectan las cosas (el vendedor *registra* productos, el pedido *tiene* factura…) los convertí en relaciones.

Cuando algo era solo un dato suelto (como el correo), lo dejé como atributo y no como clase.

---

## Por qué Usuario es una clase abstracta

Puse `Usuario` como clase base y la marqué como abstracta. El documento le dedica toda una sección a los usuarios, así que claramente es información que el sistema maneja. La hice abstracta porque nunca existe un usuario "en general": siempre es un comprador, un vendedor, etc. O sea, no tiene sentido crear un objeto `Usuario` suelto.

---

## Por qué unos roles son subclases y otros no

Esta fue una de las decisiones que más pensé.

Solo hice subclases de `Usuario` para **los roles que agregan información propia**: `Comprador` (tiene direcciones y estado comercial), `Vendedor` (tiene su catálogo y sus bodegas) y `OperadorLogistico` (tiene bodegas asignadas).

En cambio, `Administrador` y `Supervisor` **no los hice clases**. El documento no les da ningún dato extra respecto a un usuario normal, así que crear una clase para ellos sería una clase vacía que no aporta nada. Por eso los dejé como valores del atributo `rol`: un administrador es simplemente un `Usuario` con `rol = ADMINISTRADOR`.

La regla que seguí fue: *creo una subclase solo si el rol trae atributos propios; si no, es solo un valor del rol*. Igual se cumple que cada usuario tiene un solo rol (regla RG-02).

---

## Por qué separé la dirección en su propia clase

El comprador tiene una dirección principal y además puede tener varias direcciones adicionales. Como puede tener **varias**, no me servía dejarlo como un solo campo de texto, así que hice una clase `Direccion` y marqué con un campo cuál es la principal.

---

## Por qué Producto es abstracta y tiene dos tipos

El documento dice que hay productos físicos (necesitan inventario y envío) y digitales (se entregan de una vez tras el pago). Como se comportan distinto, hice `Producto` abstracta y dos subclases: `ProductoFisico` y `ProductoDigital`. A cada una le puse un dato que solo tiene ella (el peso en el físico, el archivo o enlace en el digital), así cada subclase se justifica sola.

---

## Por qué las variantes son una clase

En el documento "variantes" es una lista (color, talla, modelo). Como es una lista de cosas con su propia estructura, la saqué a una clase `Variante` en vez de dejarla como texto.

---

## Por qué el inventario es una clase que une producto y bodega

El documento dice que el inventario tiene que estar ligado sí o sí a un producto y a una bodega. La cantidad disponible no es solo del producto ni solo de la bodega: depende de los dos juntos (por ejemplo, "cuántos hay" no tiene respuesta si no digo en qué bodega). Por eso `Inventario` queda en medio de `Producto` y `Bodega`, guardando la cantidad. Además dejé claro que nunca puede haber cantidades negativas.

---

## Por qué agregué MovimientoInventario

El documento lista los movimientos que puede tener el inventario: ingreso, reserva, salida por venta, ajuste y devolución. Cada movimiento tiene su tipo, su cantidad y su fecha, y el sistema necesita llevar el historial. Por eso hice una clase aparte para los movimientos en vez de guardar solo el último.

---

## Por qué el carrito y el pedido son clases distintas

Aquí el documento es un poco confuso, porque nombra el "carrito" como el primer estado del pedido, pero también como un objetivo aparte. Decidí dejarlos separados porque para mí son cosas distintas: el carrito es una selección provisional que se puede cambiar, y el pedido ya es un compromiso formal que no se puede modificar una vez finalizado. Cuando el comprador confirma el carrito, se genera el pedido.

(Sé que también se podía dejar el carrito como el primer estado del pedido; esa opción también sería válida, pero preferí separarlos para no mezclar algo editable con algo que no se puede tocar.)

---

## Por qué hice ItemCarrito y LineaPedido

Tanto el carrito como el pedido tienen varios productos, y de cada uno hay que saber la cantidad (y en el pedido, el precio). Como ese dato depende de la combinación producto + pedido (o producto + carrito), lo puse en clases intermedias. En `LineaPedido` guardo el precio del momento de la compra, para que si el producto cambia de precio después no se altere un pedido ya hecho.

---

## Por qué factura, envío, devolución y reembolso van aparte

Cada una es un objetivo distinto del sistema y tiene sus propios datos y su propio estado, así que las hice clases separadas ligadas al pedido. El envío solo aplica a productos físicos. El reembolso lo colgué de la devolución, porque primero se devuelve el producto y después se hace el reembolso.

---

## Por qué usé enumeraciones para los estados

Los estados y tipos que aparecen en el documento (activo/bloqueado, publicado/suspendido/descontinuado, físico/digital, etc.) son listas cerradas de valores. Los puse como enumeraciones para que solo se puedan usar esos valores y no cualquier texto.

---

## Qué atributos me inventé y cuáles venían en el documento

El documento es de negocio, no técnico, así que varios datos que hacían falta (fechas, identificadores, precios, totales) no estaban escritos literalmente. Los agregué porque el modelo los necesita para funcionar, y en la documentación de clases marqué cuáles vienen del documento y cuáles son míos, para ser transparente.

---

## Qué dejé por fuera a propósito

- **Lógica de negocio (métodos):** por ahora solo modelé la estructura (los datos). El código incluye los get/set porque el lenguaje los pide, pero no metí reglas ni operaciones todavía.
- **Pantallas, base de datos, seguridad, arquitectura:** el propio documento dice que eso está fuera del alcance, así que no lo modelé.
- **Administrador y Supervisor como clases:** los dejé como valores del rol porque no tienen datos propios (lo expliqué arriba).

---

## Cómo el modelo cubre cada objetivo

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
| OBJ-12 Consulta administrativa | El rol `Supervisor` (solo lectura) sobre todo el modelo |

Con esta tabla muestro que cada objetivo del documento tiene al menos una clase que lo cubre.
