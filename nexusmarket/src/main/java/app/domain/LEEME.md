# Clases del dominio — NexusMarket

Estructura:

- `models/` — las entidades del negocio (20 clases).
- `enums/` — las enumeraciones de estados y tipos (13 enums).

Notas:
- Son POJOs en Java plano (atributos privados + get/set), sin dependencias externas.
- Paquete raíz: `app.domain`. Copia la carpeta `app` dentro de `src/main/java` de tu proyecto.
- `Usuario` y `Producto` son abstractas.
- `Administrador` y `Supervisor` no son clases: son valores de `RolUsuario`.
