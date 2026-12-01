public class Main {
    static void main(String[] args) {
        // 1. Creamos los objetos de datos (las jugadas sueltas)
        JugadaAjedrez j1 = new JugadaAjedrez(1, "Peón blanco", "e4");
        JugadaAjedrez j2 = new JugadaAjedrez(1, "Peón negro", "e5");
        JugadaAjedrez j3 = new JugadaAjedrez(2, "Caballo blanco", "Cf3");

        // 2. Metemos cada jugada dentro de su propio Nodo (todavía están desconectados: siguiente = null)
        EstructuraConexion nodo1 = new EstructuraConexion(j1);
        EstructuraConexion nodo2 = new EstructuraConexion(j2);
        EstructuraConexion nodo3 = new EstructuraConexion(j3);

        nodo1.definirConexiones(nodo2);
        nodo2.definirConexiones(nodo3);

        //Prueba de los turno siguientes
        System.out.println("--- Historial de la partida ---");
        EstructuraConexion actual = nodo1; // Creamos un puntero auxiliar que empieza en el primer nodo

        while (actual != null) {
            System.out.println(actual.getDato()); // Imprime la jugada del nodo actual
            actual = actual.getSiguiente();       // Salta al siguiente nodo de la cadena
        }

        //Prueba de los turnos anteriores
        System.out.println("--- Historial de la partida (de la última a la primera jugada) ---");
        actual = nodo3; // Creamos un puntero auxiliar que empieza en el primer nodo

        while (actual != null) {
            System.out.println(actual.getDato()); // Imprime la jugada del nodo actual
            actual = actual.getPrev();       // Salta al siguiente nodo de la cadena
        }
    }
}
