# Speaker Notes — Manejo de Errores

## Slide 1 — Título

Presentar objetivos. Mencionar que hoy no veremos try-catch ni tipos checked/unchecked — el foco es **qué hacer cuando un parámetro no es válido**.

## Slide 2 — Parámetros inválidos

Mostrar `elipsificar` en JShell (branch `session/00-baseline`):

```bash
git checkout session/00-baseline
jshell -q
/open examples/jshell/01-elipsificar.jsh
elipsificar("Hola mundo desde Java", 5)
```

Pregunta socrática: «¿Qué pasa si pasamos null?» → ejecutar `elipsificar(null, 10)` y mostrar NPE.

## Slide 3 — Tres metas

Explicar cada punto brevemente. Ejemplo de circunnavegar bien: aceptar "123.456.789" en un documento de identidad (mencionar sin demo). Ejemplo de circunnavegar mal: devolver "" en elipsificar.

## Slide 4 — Esconder el error

```bash
git checkout session/01-esconde-error
/open examples/jshell/01-elipsificar.jsh
elipsificar(null, 10)    // retorna "" — silencio
elipsificar("", 10)      // retorna ""
elipsificar("Hola", -1)  // retorna ""
```

Contrastar: el programa «funciona» pero el bug está oculto. Hacer las tres preguntas del slide.

## Slide 5 — Fallo ruidoso

```bash
git checkout session/02-stacktrace
/open examples/jshell/01-elipsificar.jsh
elipsificar(null, 10)    // IllegalArgumentException + stack trace
```

Destacar: el programa se detiene. Es incómodo — y eso es bueno para el desarrollador.

## Slide 6 — Stack trace

Mostrar el stack trace en JShell. Explicar que en una app web el usuario vería un mensaje amigable, pero el desarrollador/QA necesita ver el trace durante desarrollo.

## Slide 7 — Arreglar el código

Mensaje clave: un parámetro inválido es un bug. La validación no «arregla» — **señala** dónde está el problema. El fix está en el caller.

## Slide 8 — Mensajes útiles

```bash
git checkout session/03-mensajes
/open examples/jshell/01-elipsificar.jsh
elipsificar(null, 10)     // mensaje específico para null
elipsificar("", 10)       // mensaje para vacío
elipsificar("Hola", -1)   // mensaje con valor -1
```

Mostrar la diferencia con el branch anterior (sin mensaje).

## Slide 9 — Validaciones

```bash
git checkout session/04-validaciones
/open examples/jshell/01-elipsificar.jsh
/list
```

Mostrar la clase `Validaciones` y cómo `elipsificar` queda más legible.

## Slide 10 — Resumen

Repasar los 5 puntos. Abrir preguntas. Indicar que en `main` están todas las variantes en `examples/jshell/variants/`.

## Calentamiento (inicio de sesión, slides 1–2)

Antes de elipsificar:

```bash
/open examples/jshell/00-calentamiento.jsh
demoThrow()
demoDivision()
```

Explicar que la excepción interrumpe el flujo y las líneas siguientes no se ejecutan.
