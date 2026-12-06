// una opción de respuesta (A, B o C)
// de las tres, solo una es la correcta

public class Answer {

    private char etiqueta;     // 'A', 'B' o 'C'
    private String texto;      // lo que lee el usuario
    private boolean correcta;  // true si esta es la buena

    public Answer(char etiqueta, String texto, boolean correcta) {
        this.etiqueta = etiqueta;
        this.texto = texto;
        this.correcta = correcta;
    }

    public char getEtiqueta() {
        return etiqueta;
    }

    public String getTexto() {
        return texto;
    }

    public boolean isCorrecta() {
        return correcta;
    }

    // así se ve una respuesta al imprimirla: "A) texto"
    @Override
    public String toString() {
        return etiqueta + ") " + texto;
    }
}
