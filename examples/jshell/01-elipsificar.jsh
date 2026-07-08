// Validaciones — librería mínima (Códigos 06–07 del material BOGOTA JVM)
class Validaciones {
    static String requiereNoSerVacio(String s, String mensaje) {
        if (s.isEmpty()) {
            throw new IllegalArgumentException(mensaje);
        }
        return s;
    }
    static int requiereSerPositivo(int n, String mensaje) {
        if (n <= 0) {
            throw new IllegalArgumentException(mensaje);
        }
        return n;
    }
}

// elipsificar — usando Validaciones
String elipsificar(String texto, int longitud) {
    Objects.requireNonNull(texto, "El texto no puede ser null");
    Validaciones.requiereNoSerVacio(texto, "El texto no puede estar vacío");
    Validaciones.requiereSerPositivo(longitud,
        "La longitud debe ser positiva. Valor actual es " + longitud);

    var espacio = texto.indexOf(' ', longitud);
    var indiceCorte = (espacio != -1) ? espacio : texto.length();
    var cortada = texto.substring(0, indiceCorte);
    return (cortada.length() < texto.length())
        ? String.format("%s…", cortada)
        : texto;
}
