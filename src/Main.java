// punto de entrada del programa

public class Main {

    public static void main(String[] args) {
        QuizEngine motor = new QuizEngine();

        motor.iniciar();              // juego completo, con el "jugar otra vez"
        motor.mostrarEstadisticas();  // resumen de todas las partidas
    }
}
