import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// resultado de una partida terminada
// la fecha se toma sola al crearla y el porcentaje sale de los aciertos y fallos

public class GameRecord {

    private String username;
    private LocalDateTime fechaFin;
    private int aciertos;
    private int fallos;
    private double porcentaje;

    public GameRecord(String username, int aciertos, int fallos) {
        this.username = username;
        this.aciertos = aciertos;
        this.fallos = fallos;
        this.fechaFin = LocalDateTime.now();   // momento en que acaba la partida

        int total = aciertos + fallos;

        // regla de tres: cuántos aciertos hay de cien
        double porcentaje = 0;
        if (total > 0) {
            porcentaje = aciertos * 100.0 / total;

            // redondeo a 2 decimales: muevo la coma, redondeo y la devuelvo
            porcentaje = Math.round(porcentaje * 100) / 100.0;
        }

        this.porcentaje = porcentaje;
    }

    public String getUsername() {
        return username;
    }

    public LocalDateTime getFechaFin() {
        return fechaFin;
    }

    public int getAciertos() {
        return aciertos;
    }

    public int getFallos() {
        return fallos;
    }

    public double getPorcentaje() {
        return porcentaje;
    }

    // así se ve una partida en las estadísticas
    @Override
    public String toString() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        return "Jugador: " + username
                + " | Data: " + fechaFin.format(formato)
                + " | Encerts: " + aciertos
                + " | Errors: " + fallos;
    }
}
