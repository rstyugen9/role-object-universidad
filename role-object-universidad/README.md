# Role Object: personas con roles en una universidad

## Problema y caso de uso
En una universidad una misma persona puede ser **estudiante**, **docente** y **tutor** a la vez: Carlos imparte clases y además cursa una maestría; Ana estudia y también asesora a otros alumnos. Modelarlo con herencia (`Estudiante`, `Docente`, `EstudianteTutor`, `DocenteEstudiante`...) provoca una explosión de subclases y no permite que alguien gane o pierda un rol con el tiempo.

Con Role Object, la identidad (`id`, `nombre`) vive en un único objeto `Persona` y cada responsabilidad opcional vive en un **objeto de rol** separado que la persona administra.

## Patrón aplicado: Role Object
| Rol del patrón | Clase |
|---|---|
| Core Object (identidad y registro de roles) | `Persona` |
| Role (interfaz común) | `RolPersona` |
| Roles concretos | `RolEstudiante`, `RolDocente`, `RolTutor` |
| Client | `ClienteUniversidad` |

## Estructura de carpetas
```
.
├── README.md
├── ejecutar.sh                       # compila y ejecuta
├── src/universidad/
│   ├── Principal.java
│   ├── base/     Persona, RolPersona
│   ├── roles/    RolEstudiante, RolDocente, RolTutor
│   └── cliente/  ClienteUniversidad
└── docs/
    ├── flujo_agentico.md
    ├── infografia_patron.png
    ├── ejecucion_ejemplo.txt         # salida de una ejecución real
    └── uml/
        ├── diagrama_clases.svg
        └── diagrama_secuencia.svg
```

## Requisitos
- JDK 17 o superior (probado con Java 21).
- No requiere internet ni librerías externas.

## Cómo ejecutar
```bash
./ejecutar.sh
```
O manualmente:
```bash
mkdir -p out
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -Dfile.encoding=UTF-8 -cp out universidad.Principal
```
En Windows (PowerShell): `javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src -Filter *.java).FullName` y luego `java -cp out universidad.Principal`.

## Qué demuestra la ejecución
1. **Varios roles en una misma entidad:** Ana es Estudiante y Tutor; Carlos es Docente y Estudiante.
2. **Cada rol ejecuta su operación:** Ana se inscribe (rol Estudiante) y asesora a Luis (rol Tutor); Carlos califica (rol Docente) y se inscribe en un seminario (rol Estudiante).
3. **Rol ausente:** si la persona no tiene el rol, `obtenerRol` devuelve `Optional` vacío y el cliente muestra un mensaje explícito. Tampoco se puede calificar a alguien sin rol de estudiante.
4. **Agregar y quitar roles sin subclases:** a Luis se le agrega `RolTutor` en ejecución y a Ana se le quita; la clase `Persona` no cambia.

La salida completa está en `docs/ejecucion_ejemplo.txt`.

## Cómo se asignan y consultan los roles
- **Asignar:** el rol se crea con la persona y se registra: 
  ```java
  persona.agregarRol(new RolTutor(persona));
  ```
  `Persona` rechaza un rol que pertenezca a otra persona. Si ya existía un rol del mismo tipo, lo reemplaza.
- **Quitar:** `persona.quitarRol(RolTutor.class)` devuelve `true` si lo tenía.
- **Consultar:** `persona.obtenerRol(RolTutor.class)` devuelve un `Optional` con el rol, y `persona.tieneRol(RolTutor.class)` un booleano. `persona.listarRoles()` muestra los roles activos.
- **Agregar un rol nuevo al sistema:** crear una clase que implemente `RolPersona` (por ejemplo `RolInvestigador`) y registrarla; `Persona` no se modifica.

## Diferencia frente a Strategy
- **Strategy** intercambia **algoritmos** de una misma responsabilidad: el contexto delega en una estrategia (por ejemplo, distintas formas de calcular un descuento) y las estrategias son intercambiables entre sí porque comparten la misma operación.
- **Role Object** asigna **responsabilidades distintas** a una misma identidad: los roles no son intercambiables (un docente califica, un tutor asesora), pueden estar activos **varios a la vez** y cada uno aporta operaciones propias que el cliente obtiene por tipo.

En resumen, Strategy responde «¿qué algoritmo uso para esto?»; Role Object responde «¿qué papeles cumple esta entidad ahora?».

## Limitaciones
- El cliente debe consultar el rol y manejar su ausencia.
- Los roles que dependen de otros (Docente y Tutor consultan `RolEstudiante`) aumentan el acoplamiento.
- La búsqueda por tipo es en tiempo de ejecución, no en compilación.
- Si solo existiera un rol fijo, una subclase sería más simple.

## Documentación adicional
- Flujo de trabajo asistido: [`docs/flujo_agentico.md`](docs/flujo_agentico.md)
- UML: [`docs/uml/diagrama_clases.svg`](docs/uml/diagrama_clases.svg) y [`docs/uml/diagrama_secuencia.svg`](docs/uml/diagrama_secuencia.svg)
- Infografía: [`docs/infografia_patron.png`](docs/infografia_patron.png)
