// elipsificar — lanza excepción sin mensaje (Código 01 del material BOGOTA JVM)
String elipsificar(String texto, int longitud) {
    if (texto == null || texto.isEmpty() || longitud <= 0) {
        throw new IllegalArgumentException();
    }
    var espacio = texto.indexOf(' ', longitud);
    var indiceCorte = (espacio != -1) ? espacio : texto.length();
    var cortada = texto.substring(0, indiceCorte);
    return (cortada.length() < texto.length())
        ? String.format("%s…", cortada)
        : texto;
}
