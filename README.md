# Kata 1: familiarización con IntelliJ IDEA y Git

Ingeniería de Software 2 (ULPGC) · HOUYAME LIAZIDI DAOUDI

## Objetivo

Crear, ejecutar, depurar y refactorizar un microproyecto Java con IntelliJ IDEA, practicando el flujo básico de Git y GitHub.

## Vídeo explicativo

https://youtu.be/7XscTG3XPF8

## Dependencias

- JDK 26
- Maven (incluido en IntelliJ IDEA)

## Compilar y ejecutar

1. Abrir la carpeta del proyecto en IntelliJ IDEA.
2. Comprobar que el JDK del proyecto es el 26 (`File > Project Structure > Project`).
3. Ejecutar `software.ulpgc.katas.Main` (`Shift+F10`).

Salida esperada: `TuNombre tiene 21 años`

## Estructura

```
src/main/java/software/ulpgc/katas/
├── Person.java
└── Main.java
pom.xml
```

- `Person`: record de dominio con `name` y `birthday`. Rechaza valores nulos y calcula la edad con `age()`. El método privado `toYears` convierte días en años usando `DAYS_PER_YEAR`.
- `Main`: crea una persona y muestra su nombre y edad. No contiene lógica de cálculo.

## Flujo Git

- `main`: rama principal con la versión final evaluable.
- `develop`: rama de trabajo, con commits pequeños.
- Integración de `develop` en `main` con merge `--no-ff` y push de ambas ramas a GitHub.

## Repeticiones

| Repetición | Entidad | Variación |
|---|---|---|
| 1 | `Person` | Creación del proyecto desde cero |
| 2 | `Student` | Repositorio clonado y cambio de nombre de la entidad |
| 3 | `Person` | Versión final, grabada en vídeo |

Los commits de cada repetición llevan el prefijo `Rep 1:`, `Rep 2:` o `Rep 3:`.

## Verificación manual

- [ ] `Main` se ejecuta y la edad coincide con la esperada.
- [ ] Breakpoint en el constructor: se observan `name` y `birthday`.
- [ ] Breakpoint en `age()`: se entra en `toYears` y se observa `days`.
- [ ] Refactorización `ToYears` a `toYears` con `Shift+F6`.
- [ ] Existen las ramas `main` y `develop` en GitHub.
- [ ] El clon limpio compila y se ejecuta.

## Atajos usados

| Atajo | Uso |
|---|---|
| `Alt+Insert` | Generar código |
| `Alt+Enter` | Arreglos rápidos |
| `Ctrl+Alt+L` | Formatear |
| `Shift+F6` | Renombrar |
| `Ctrl+Alt+C` | Extraer constante |
| `Shift+F10` / `Shift+F9` | Ejecutar / depurar |
| `Ctrl+F8` | Breakpoint |
| `F7`, `F8`, `F9` | Control del depurador |
| `Ctrl+K` / `Ctrl+Shift+K` | Commit / push |
