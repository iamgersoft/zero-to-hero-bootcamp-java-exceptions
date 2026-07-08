# Validation — Deck Manejo de Errores

## Slides HTML

- [ ] `decks/manejo-errores/html/index.html` abre en navegador sin errores de consola
- [ ] Navegación con flechas, espacio, Home/End funciona
- [ ] Barra de progreso y contador actualizan correctamente
- [ ] 10 slides presentes, cada uno con un claim visible
- [ ] Sin referencias a checked/unchecked, try-catch ni throws

## JShell — archivos comunes (todos los branches)

- [ ] `00-calentamiento.jsh` carga sin error; `demoThrow()` lanza excepción
- [ ] `02-demo-casos.jsh` carga sin error (solo comentarios)

## JShell — por branch

| Branch | Comando | Resultado esperado |
|--------|---------|-------------------|
| `session/00-baseline` | `elipsificar("Hola mundo", 5)` | `"Hola…"` |
| `session/00-baseline` | `elipsificar(null, 10)` | `NullPointerException` |
| `session/01-esconde-error` | `elipsificar(null, 10)` | `""` |
| `session/02-stacktrace` | `elipsificar(null, 10)` | `IllegalArgumentException` (sin mensaje) |
| `session/03-mensajes` | `elipsificar(null, 10)` | `IllegalArgumentException: El parámetro texto no puede ser null` |
| `session/03-mensajes` | `elipsificar("Hola", -1)` | mensaje con «Actual es -1» |
| `session/04-validaciones` | `elipsificar(null, 10)` | `NullPointerException` con mensaje de requireNonNull |

## Main — variantes de referencia

- [ ] `variants/00-baseline.jsh` … `variants/04-validaciones.jsh` presentes
- [ ] Cada variante carga y compila en JShell

## Documentación

- [ ] README con mapa de branches y quick start
- [ ] `docs/session-guide.md` con timing ~50 min
- [ ] `examples/jshell/README.md` con comandos útiles

## Verificado

Fecha: _pendiente_
Por: _agente de implementación_
