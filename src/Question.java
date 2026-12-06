// una pregunta con su enunciado, su categoría y sus 3 respuestas

public class Question {

    private String enunciado;
    private String categoria;
    private Answer[] respuestas;   // siempre 3: A, B y C

    public Question(String enunciado, String categoria, Answer[] respuestas) {
        this.enunciado = enunciado;
        this.categoria = categoria;
        this.respuestas = respuestas;
    }

    public String getEnunciado() {
        return enunciado;
    }

    public String getCategoria() {
        return categoria;
    }

    public Answer[] getRespuestas() {
        return respuestas;
    }

    // recorre las respuestas y devuelve la que está marcada como correcta
    public Answer getRespuestaCorrecta() {
        for (int i = 0; i < respuestas.length; i++) {
            if (respuestas[i].isCorrecta()) {
                return respuestas[i];
            }
        }
        return null;
    }

    // compara la letra del usuario con la correcta
    // pedirRespuesta ya la devuelve en mayúscula, así que se comparan directas
    public boolean esCorrecta(char etiqueta) {
        Answer correcta = getRespuestaCorrecta();
        return correcta != null && etiqueta == correcta.getEtiqueta();
    }

    // una pregunta se imprime con su enunciado
    @Override
    public String toString() {
        return enunciado;
    }
}
