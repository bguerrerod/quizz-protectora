import java.util.ArrayList;
import java.util.Scanner;

// motor del juego: pide los datos, hace las preguntas, corrige,
// muestra el resultado y guarda cada partida

public class QuizEngine {

    private QuestionBank questionBank;
    private ArrayList<GameRecord> partidas;   // todas las partidas jugadas
    private Scanner teclado;                  // para leer lo que escribe el usuario
    private String username;

    public QuizEngine() {
        questionBank = new QuestionBank();
        partidas = new ArrayList<GameRecord>();
        teclado = new Scanner(System.in);
    }

    // presenta el juego, pide el nombre una vez y repite partidas hasta que se salga
    public void iniciar() {
        System.out.println("==================================================");
        System.out.println("     QUIZ - TENÈNCIA RESPONSABLE D'ANIMALS");
        System.out.println("==================================================");
        System.out.println("Respon les preguntes i aprèn a cuidar la teva mascota.");
        System.out.println("Adoptar és sempre la millor opció!");
        System.out.println();

        username = pedirUsername();

        boolean jugarOtraVez = true;

        while (jugarOtraVez) {
            jugarPartida();

            // no se sale del bucle hasta que escriba S o N
            String respuesta = "";
            while (!respuesta.equals("S") && !respuesta.equals("N")) {
                System.out.print("Vols tornar a jugar? (S/N): ");
                respuesta = teclado.nextLine().trim().toUpperCase();
            }

            jugarOtraVez = respuesta.equals("S");
        }

        teclado.close();
    }

    // una partida completa: categoría, número de preguntas, corrección y guardado
    private void jugarPartida() {
        String categoria = elegirCategoria();
        int maximo = questionBank.contarPorCategoria(categoria);
        int cantidad = pedirNumPreguntas(maximo);

        Question[] preguntas = questionBank.obtenerPreguntasAleatorias(categoria, cantidad);

        int aciertos = 0;

        for (int i = 0; i < preguntas.length; i++) {
            System.out.println();
            System.out.println("--- Pregunta " + (i + 1) + " de " + preguntas.length + " ---");
            System.out.println(preguntas[i].getEnunciado());

            Answer[] respuestas = preguntas[i].getRespuestas();
            for (int j = 0; j < respuestas.length; j++) {
                System.out.println("   " + respuestas[j]);
            }

            char elegida = pedirRespuesta();

            // si acierta se suma uno, y en los dos casos se dice cuál era la correcta
            if (preguntas[i].esCorrecta(elegida)) {
                aciertos++;
                System.out.println("Correcte!");
            } else {
                System.out.println("Incorrecte!");
            }

            System.out.println("La resposta correcta era: "
                    + preguntas[i].getRespuestaCorrecta());
        }

        int fallos = preguntas.length - aciertos;
        double porcentaje = calcularPorcentaje(aciertos, preguntas.length);

        System.out.println();
        System.out.println("==================================================");
        mostrarMensajeFinal(porcentaje);
        System.out.println("==================================================");

        // se guarda la partida en el arraylist para las estadísticas finales
        partidas.add(new GameRecord(username, aciertos, fallos));
    }

    // pide el nombre y no acepta uno vacío
    private String pedirUsername() {
        System.out.print("Escriu el teu nom d'usuari: ");
        String nombre = teclado.nextLine().trim();

        while (nombre.isEmpty()) {
            System.out.print("El nom no pot estar buit. Torna-ho a provar: ");
            nombre = teclado.nextLine().trim();
        }

        return nombre;
    }

    // muestra las categorías numeradas y devuelve la elegida
    private String elegirCategoria() {
        String[] categorias = questionBank.getCategorias();

        System.out.println();
        System.out.println("Tria una categoria:");
        for (int i = 0; i < categorias.length; i++) {
            System.out.println("   " + (i + 1) + ". " + categorias[i]);
        }

        while (true) {
            System.out.print("Número de la categoria: ");

            // hasnextint mira si lo escrito es un número, si no, se descarta la línea
            while (!teclado.hasNextInt()) {
                teclado.nextLine();
                System.out.print("Això no és un número. Escriu-ne un altre: ");
            }

            int opcion = teclado.nextInt();
            teclado.nextLine();   // limpia el salto de línea que queda pendiente

            if (opcion >= 1 && opcion <= categorias.length) {
                return categorias[opcion - 1];
            }

            System.out.println("Només hi ha " + categorias.length + " categories");
        }
    }

    // pide cuántas preguntas se quieren responder (mínimo 5, máximo las que hay)
    private int pedirNumPreguntas(int maximo) {
        System.out.println();
        System.out.println("Quantes preguntes vols respondre? (mínim 5, màxim " + maximo + ")");

        while (true) {
            System.out.print("Número de preguntes: ");

            while (!teclado.hasNextInt()) {
                teclado.nextLine();
                System.out.print("Això no és un número. Escriu-ne un altre: ");
            }

            int cantidad = teclado.nextInt();
            teclado.nextLine();

            if (cantidad >= 5 && cantidad <= maximo) {
                return cantidad;
            }

            System.out.println("Ha d'estar entre 5 i " + maximo);
        }
    }

    // pide la respuesta y no deja continuar hasta que sea a, b o c
    private char pedirRespuesta() {
        System.out.print("La teva resposta (A/B/C): ");
        String entrada = teclado.nextLine().trim().toUpperCase();

        while (!entrada.equals("A") && !entrada.equals("B") && !entrada.equals("C")) {
            System.out.println("Només pots escriure A, B o C");
            System.out.print("La teva resposta (A/B/C): ");
            entrada = teclado.nextLine().trim().toUpperCase();
        }

        return entrada.charAt(0);
    }

    // calcula el porcentaje de aciertos (se usa 100.0 para no perder los decimales)
    private double calcularPorcentaje(int aciertos, int total) {
        if (total == 0) {
            return 0;
        }
        return aciertos * 100.0 / total;
    }

    // elige el mensaje final según el tramo del porcentaje (0-33, 34-66, 67-99 y 100)
    private void mostrarMensajeFinal(double porcentaje) {
        String mensaje;

        if (porcentaje <= 33) {
            mensaje = "%s, has encertat %.2f%%. No passa res: ningú no neix sabent-ho. Repassa una mica i torna-ho a provar.";
        } else if (porcentaje <= 66) {
            mensaje = "%s, has encertat %.2f%%. Bon començament! Ja en saps força; amb una mica més de pràctica ho clavaràs.";
        } else if (porcentaje < 100) {
            mensaje = "%s, has encertat %.2f%%. Molt bé! Es nota que et preocupes pel benestar dels animals.";
        } else {
            mensaje = "%s, has encertat %.2f%%. Puntuació perfecta! Ets un autèntic amic dels animals. Enhorabona!";
        }

        // %s se sustituye por el nombre y %.2f por el porcentaje
        System.out.println(String.format(mensaje, username, porcentaje));
    }

    // muestra todas las partidas guardadas: usuario, fecha, aciertos y fallos
    public void mostrarEstadisticas() {
        System.out.println();
        System.out.println("============= ESTADÍSTIQUES =============");

        if (partidas.isEmpty()) {
            System.out.println("Encara no s'ha jugat cap partida.");
        } else {
            for (int i = 0; i < partidas.size(); i++) {
                System.out.println("Partida " + (i + 1) + " | " + partidas.get(i));
            }
        }

        System.out.println("========================================");
    }
}
