# Sistema académico (Java, consola)

Aplicación de consola para registrar administrativos, estudiantes y docentes. Proyecto académico.

## Funciones
- Menú para registrar, ver, buscar por identificación y eliminar registros (se guardan en memoria mientras el programa está abierto); no admite identificaciones repetidas.
- Administrativos: edad, aportes a salud y pensión (4 % cada uno), auxilio de transporte y sueldo neto (valores de Colombia 2026, cálculo simplificado).
- Estudiantes: registro de tres notas (0 a 5) y promedio.
- Docentes: áreas específicas y evaluación con tres preguntas.

## Conceptos aplicados
Programación orientada a objetos (herencia, clase abstracta, encapsulamiento) y patrón Modelo-Vista-Controlador.

## Cómo ejecutarlo
Requiere JDK 19 o superior. Se puede abrir en NetBeans, o desde la terminal:

```bash
javac -encoding UTF-8 -d build/classes src/*/*.java
java -cp build/classes proyacademico.ProyAcademico
```
