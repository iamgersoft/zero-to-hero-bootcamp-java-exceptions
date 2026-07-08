// Calentamiento — excepciones interrumpen el flujo
// Ejecutar: jshell -q → /open examples/jshell/00-calentamiento.jsh
// Luego invocar: demoThrow()  y  demoDivision()

void demoThrow() {
    if (true) {
        throw new IllegalArgumentException("algo salió mal");
    }
    System.out.println("esta línea no se ejecuta");
}

void demoDivision() {
    int x = 10 / 0;
}
