public class JugadaAjedrez {
    private int numeroTurno;
    private String pieza;
    private String movimiento;

    public JugadaAjedrez(int numeroTurno, String pieza, String movimiento) {
        this.numeroTurno = numeroTurno;
        this.pieza = pieza;
        this.movimiento = movimiento;
    }

    @Override
    public String toString() {
        return "Turno " + numeroTurno + ": " + pieza + " -> " + movimiento;
    }
}
