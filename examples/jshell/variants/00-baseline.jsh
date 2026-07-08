// elipsificar — sin validación (baseline)
String elipsificar(String texto, int longitud) {
    var espacio = texto.indexOf(' ', longitud);
    var indiceCorte = (espacio != -1) ? espacio : texto.length();
    var cortada = texto.substring(0, indiceCorte);
    return (cortada.length() < texto.length())
        ? String.format("%s…", cortada)
        : texto;
}
