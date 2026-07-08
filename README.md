# Bootcamp Java — Manejo de Errores (Validación de Parámetros)

Material de capacitación (~50 min) sobre validación de parámetros y manejo de errores en Java, con ejemplos ejecutables en JShell y slides de apoyo.

Inspirado en el [Starter Kit BOGOTA JVM — Manejo de Errores](https://www.bogotajvm.com.co/starter-kit/manejo-de-errores/) (CC BY 4.0).

## Objetivos de aprendizaje

- Entender que lanzar una excepción **interrumpe** el flujo del programa y hace visible un error.
- Contrastar **esconder errores** (devolver un valor por defecto) con **fallar ruidosamente** (`throw`).
- Escribir **mensajes de error útiles**: uno por condición, con el valor actual.
- Organizar validaciones en una clase helper (`Validaciones`) para mantener el código legible.

## Prerrequisitos

Ya se cubrieron en sesiones anteriores: variables, funciones, operadores, strings, ciclos y condicionales.

## Inicio rápido

```bash
# Desde la raíz del repo
jshell -q
/open examples/jshell/00-calentamiento.jsh
/open examples/jshell/01-elipsificar.jsh
/open examples/jshell/02-demo-casos.jsh
```

Abrir las slides en el navegador:

```bash
xdg-open decks/manejo-errores/html/index.html
```

## Mapa de branches

Cada branch muestra `elipsificar` en una etapa distinta. El instructor hace `git checkout` entre demos.

| Branch | Propósito | Comportamiento de `01-elipsificar.jsh` |
|--------|-----------|----------------------------------------|
| `session/00-baseline` | Sin validación | Falla con NPE si `texto` es null |
| `session/01-esconde-error` | Error silencioso | `return ""` ante parámetros inválidos |
| `session/02-stacktrace` | Falla ruidosa | `throw new IllegalArgumentException()` |
| `session/03-mensajes` | Mensajes claros | Un `if` por condición con mensaje específico |
| `session/04-validaciones` | Código limpio | Clase `Validaciones` + `Objects.requireNonNull` |
| `main` | Material completo (referencia post-sesión) | Versión final + variantes en `variants/` |

Orden sugerido durante la sesión:

```bash
git checkout session/00-baseline
# ... demo ...
git checkout session/01-esconde-error
# ... demo ...
git checkout session/02-stacktrace
# ... demo ...
git checkout session/03-mensajes
# ... demo ...
git checkout session/04-validaciones
```

### Alternativa sin cambiar de branch

En `main`, los archivos en `examples/jshell/variants/` contienen cada versión de `elipsificar`. Cargar el que corresponda:

```bash
/open examples/jshell/variants/01-esconde-error.jsh
```

## Estructura del repositorio

```
examples/jshell/
  00-calentamiento.jsh       # throw básico + flujo interrumpido
  01-elipsificar.jsh         # versión según branch activo
  02-demo-casos.jsh          # invocaciones de prueba (ejecutar manualmente)
  variants/                  # todas las versiones (solo en main)
docs/
  session-guide.md           # Runbook del instructor (~50 min)
decks/manejo-errores/        # Slides HTML
```

## Documentación adicional

- [Guía de sesión para el instructor](docs/session-guide.md)
- [Comandos JShell útiles](examples/jshell/README.md)

## Fuera de alcance (esta sesión)

- Tipos checked vs unchecked
- `try-catch`, `throws`, `finally`
- Excepciones personalizadas
