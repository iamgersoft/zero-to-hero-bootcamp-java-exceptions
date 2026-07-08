# JShell — Comandos útiles para la sesión

Ejecutar siempre desde la **raíz del repositorio**.

## Inicio

```bash
jshell -q    # Modo conciso (recomendado para proyector)
```

## Cargar ejemplos

```bash
/open examples/jshell/00-calentamiento.jsh
/open examples/jshell/01-elipsificar.jsh
/open examples/jshell/02-demo-casos.jsh
```

Tras abrir `00-calentamiento.jsh`, invocar manualmente:

```java
demoThrow()
demoDivision()
```

Tras abrir `01-elipsificar.jsh`, ejecutar los casos de demo:

```java
elipsificar("Hola mundo desde Java", 5)   // caso feliz
elipsificar(null, 10)                      // texto null
elipsificar("", 10)                        // texto vacío
elipsificar("Hola", -1)                    // longitud inválida
```

## Variantes de referencia (solo en `main`)

```bash
/open examples/jshell/variants/01-esconde-error.jsh
/open examples/jshell/variants/02-stacktrace.jsh
/open examples/jshell/variants/03-mensajes.jsh
/open examples/jshell/variants/04-validaciones.jsh
```

## Comandos útiles

| Comando | Descripción |
|---------|-------------|
| `-q` al iniciar | Salida concisa (equivalente a `--feedback concise`) |
| `/list` | Lista snippets definidos |
| `/methods` | Lista métodos definidos |
| `/drop N` | Elimina el snippet número N |
| `/reset` | Limpia todo el estado de JShell |
| `/exit` | Sale de JShell |

## Notas importantes

- Las excepciones se muestran al **ejecutar** la línea que las provoca.
- Los métodos en `.jsh` se cargan como snippets; hay que invocarlos manualmente.
- Cada branch de sesión modifica solo `01-elipsificar.jsh`; calentamiento y casos de demo son iguales en todos.
- Hacer `git checkout` al branch correspondiente **antes** de abrir `01-elipsificar.jsh`.
