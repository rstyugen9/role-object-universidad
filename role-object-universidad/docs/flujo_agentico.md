# Flujo agéntico (trabajo asistido con IA)

## Objetivo
Implementar en Java el patrón Role Object con personas que combinan roles (Estudiante, Docente, Tutor) y generar la documentación obligatoria: README, UML en SVG e infografía.

## Entradas
- Enunciado de la actividad (caso de uso, criterios de aceptación y entregables).
- Decisión propia: dominio universitario y que todo el código, nombres y mensajes estén en español.
- Indicación de generar también la infografía, sin importar la mención de trabajo en equipo del enunciado.
- Estructura y scripts de los proyectos anteriores reutilizados como base.

## Pasos
1. Definir los roles del patrón: objeto base con identidad, interfaz común de rol, roles concretos y cliente.
2. Generar el código Java (`base`, `roles`, `cliente`, `Principal`).
3. Compilar y ejecutar para verificar: roles combinados, operación de cada rol, rol ausente y alta/baja de roles en ejecución.
4. Generar los diagramas de clases y de secuencia como SVG con un script y validar que sean XML correcto.
5. Generar la infografía PNG y revisar visualmente su maquetación.
6. Redactar el README (incluida la comparación con Strategy) y este documento.

## Agentes o herramientas utilizadas
- Claude (asistente de IA): diseño, código y redacción.
- JDK 21 (`javac` / `java`): compilación y ejecución.
- Python 3 con Pillow: infografía PNG.
- Python 3 (script de texto): diagramas SVG.

## Archivos generados
- `src/universidad/**` (código Java), `ejecutar.sh`, `.gitignore`
- `README.md`
- `docs/flujo_agentico.md`
- `docs/ejecucion_ejemplo.txt`
- `docs/uml/diagrama_clases.svg`, `docs/uml/diagrama_secuencia.svg`
- `docs/infografia_patron.png`

## Validación humana
La IA no sustituye la revisión de la persona responsable. Antes de entregar, verificar y marcar:

- [ ] Ejecuté `./ejecutar.sh` en mi equipo y obtuve la salida esperada.
- [ ] Puedo explicar por qué `Persona` no necesita subclases para combinar roles.
- [ ] Puedo explicar la diferencia con Strategy con mis palabras.
- [ ] Abrí los dos SVG en un navegador y comprobé que coinciden con el código.
- [ ] Revisé la infografía y ajusté lo que no me representa.
- [ ] Hice commits propios con mensajes claros y subí la URL del repositorio a Classroom.

Observaciones propias: _(anota aquí qué cambiaste o corregiste)_
