# Guía de sesión — Manejo de Errores (50 min)

Runbook para el instructor. Duración total: **~50 minutos**.

## Antes de la sesión

1. Verificar que Java (JShell) está instalado: `jshell --version`
2. Clonar el repo y ubicarse en la raíz del proyecto
3. Abrir las slides: `xdg-open decks/manejo-errores/html/index.html`
4. Tener una terminal con JShell listo

## Timing sugerido

| Min | Actividad | Branch | Slides | JShell |
|-----|-----------|--------|--------|--------|
| 0–5 | Intro: excepciones interrumpen el flujo | — | 1–2 | `00-calentamiento.jsh` |
| 5–10 | `elipsificar` sin validación | `session/00-baseline` | 2 | caso feliz + NPE con null |
| 10–18 | Esconder el error (`return ""`) | `session/01-esconde-error` | 3–4 | mismos casos → silencio |
| 18–28 | Lanzar excepción + stack trace | `session/02-stacktrace` | 5–6 | contraste ruidoso |
| 28–38 | Mensajes diferenciados | `session/03-mensajes` | 7–8 | un caso por mensaje |
| 38–48 | Clase `Validaciones` | `session/04-validaciones` | 9 | código más legible |
| 48–50 | Resumen y preguntas | `main` | 10 | — |

## Flujo de demo por bloque

### Bloque 0: Calentamiento (0–5 min)

```bash
jshell -q
/open examples/jshell/00-calentamiento.jsh
demoThrow()
demoDivision()
```

Puntos clave:
- Una excepción **interrumpe** el flujo normal del programa.
- Las líneas después del `throw` no se ejecutan.
- JShell muestra el **stack trace** en consola.

### Bloque 1: Baseline (5–10 min)

```bash
git checkout session/00-baseline
jshell -q
/open examples/jshell/01-elipsificar.jsh
```

Ejecutar manualmente:

```java
elipsificar("Hola mundo desde Java", 5)
elipsificar(null, 10)
```

Puntos clave:
- Sin validación, `null` provoca `NullPointerException`.
- Introducir la función `elipsificar` como ejemplo recurrente.

### Bloque 2: Esconder error (10–18 min)

```bash
git checkout session/01-esconde-error
jshell -q
/open examples/jshell/01-elipsificar.jsh
```

```java
elipsificar(null, 10)
elipsificar("", 10)
elipsificar("Hola", -1)
```

Puntos clave:
- Todos devuelven `""` — el programa «sigue funcionando».
- Nadie se entera del bug hasta mucho después (o nunca).
- Preguntas socráticas: ¿por qué el texto podría ser null?

### Bloque 3: Stack trace (18–28 min)

```bash
git checkout session/02-stacktrace
jshell -q
/open examples/jshell/01-elipsificar.jsh
```

```java
elipsificar(null, 10)
```

Puntos clave:
- `throw new IllegalArgumentException()` detiene el programa.
- El stack trace indica dónde falló — útil para el desarrollador.
- Contrastar con el bloque anterior: ruidoso vs silencioso.

### Bloque 4: Mensajes (28–38 min)

```bash
git checkout session/03-mensajes
jshell -q
/open examples/jshell/01-elipsificar.jsh
```

```java
elipsificar(null, 10)
elipsificar("", 10)
elipsificar("Hola", -1)
```

Puntos clave:
- Un `if` por condición — no mezclar mensajes.
- Incluir el valor actual en el mensaje (`Actual es -1`).
- Cada excepción dice exactamente qué falló.

### Bloque 5: Validaciones (38–48 min)

```bash
git checkout session/04-validaciones
jshell -q
/open examples/jshell/01-elipsificar.jsh
/list
```

```java
elipsificar(null, 10)
elipsificar("Hola mundo", 5)
```

Puntos clave:
- `Objects.requireNonNull` para null.
- Clase `Validaciones` con métodos reutilizables.
- El código de negocio queda más legible.

## Preguntas frecuentes

**¿Por qué no devolver `""`?**
Porque oculta el bug. El programa parece funcionar pero el error real queda enterrado.

**¿El usuario final ve el stack trace?**
No en producción — la última capa del software lo oculta. Pero en desarrollo y QA sí lo necesitamos.

**¿Qué es `IllegalArgumentException`?**
Una señal de que se pasó un parámetro inválido a un método. Indica un error de programación.

**¿Por qué no usar try-catch aquí?**
Porque el parámetro inválido es un bug de código, no una condición recuperable. La solución es corregir el caller.

## Fuera de alcance (esta sesión)

- Tipos checked vs unchecked
- `try-catch`, `throws`, `finally`
- Excepciones personalizadas
- Validaciones apiladas (color RGB del material avanzado)

## Alternativa sin cambiar de branch

En `main`, cargar variantes directamente:

```bash
git checkout main
jshell -q
/open examples/jshell/variants/01-esconde-error.jsh
```
