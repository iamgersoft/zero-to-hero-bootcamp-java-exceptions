// elipsificar — mensajes diferenciados (Código 05 del material BOGOTA JVM)
String elipsificar(String texto, int longitud) {
    if (texto == null) {
        throw new IllegalArgumentException("El parámetro texto no puede ser null");
    }
    if (texto.isEmpty()) {
        throw new IllegalArgumentException("El parámetro texto no puede estar vacío");
    }
    if (longitud <= 0) {
        throw new IllegalArgumentException(
            "El parámetro longitud debe ser positivo. Actual es " + longitud);
    }
    var espacio = texto.indexOf(' ', longitud);
    var indiceCorte = (espacio != -1) ? espacio : texto.length();
    var cortada = texto.substring(0, indiceCorte);
    return (cortada.length() < texto.length())
        ? String.format("%s…", cortada)
        : texto;
}
