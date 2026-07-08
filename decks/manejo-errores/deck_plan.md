# Deck Plan — Manejo de Errores (Validación de Parámetros)

## Audiencia

Estudiantes que aprenden Java. Ya conocen variables, funciones, operadores, strings, ciclos y condicionales.

## Tesis

Validar parámetros con excepciones hace los errores visibles de inmediato; esconderlos con valores por defecto oculta bugs, y mensajes claros más una librería de validaciones mantienen el código legible.

## Modo

HTML (sin generación de imágenes).

## Duración de la sesión

~50 minutos.

## Secuencia de slides

| # | Título | Claim principal |
|---|--------|-----------------|
| 1 | Manejo de errores: validación de parámetros | Título + objetivos de la sesión |
| 2 | ¿Qué pasa con parámetros inválidos? | `elipsificar` como ejemplo recurrente |
| 3 | Tres metas de una buena estrategia | Imposible / circunnavegar con cuidado / detectar rápido |
| 4 | Peligro: esconder el error | `return ""` parece seguro pero oculta bugs |
| 5 | Lanzar excepción = fallo ruidoso | `throw` detiene el programa; el desarrollador lo nota |
| 6 | El stack trace en desarrollo | JShell lo muestra; en producción la última capa lo oculta |
| 7 | La solución real es arreglar el código | Validar en el caller; QA y pruebas |
| 8 | Mensajes de error útiles | Un mensaje por condición; incluir valor actual |
| 9 | Librería de validaciones | `Validaciones` reduce ruido visual |
| 10 | Resumen y buenas prácticas | No ocultar errores; mensajes claros; validar temprano |

## Artefactos

- `html/index.html` — deck navegable
- `html/css/deck.css` — estilos compartidos
- `html/js/deck.js` — navegación y limpieza de listeners
- `speaker_notes.md` — notas del instructor
- `html_system.md` — dirección visual
- `validation.md` — checklist de verificación

## Criterios de aceptación

- Cada slide avanza un claim concreto.
- Sin mención de checked/unchecked, try-catch ni throws.
- El deck abre localmente desde `index.html`.
- Speaker notes aportan contexto sin repetir el slide.
