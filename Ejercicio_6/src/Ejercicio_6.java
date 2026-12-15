import java.util.*;

public class Ejercicio_6 {

    static class Arista {
        int destino;
        int pesoKm;

        Arista(int destino, int pesoKm) {
            this.destino = destino;
            this.pesoKm = pesoKm;
        }

        @Override
        public String toString() {
            return destino + "(" + pesoKm + "km)";
        }
    }

    static class Estado implements Comparable<Estado> {
        int nodo;
        double g;
        double f;

        Estado(int nodo, double g, double f) {
            this.nodo = nodo;
            this.g = g;
            this.f = f;
        }

        @Override
        public int compareTo(Estado otro) {
            return Double.compare(this.f, otro.f);
        }
    }


    static void conectar(ArrayList<LinkedList<Arista>> ady, int a, int b, int pesoKm) {
        ady.get(a).add(new Arista(b, pesoKm));
        ady.get(b).add(new Arista(a, pesoKm));
    }


    static double heuristica(double[][] coord, int a, int b) {
        double dx = coord[a][0] - coord[b][0];
        double dy = coord[a][1] - coord[b][1];
        return Math.hypot(dx, dy);
    }

    static void buscarBFS(ArrayList<LinkedList<Arista>> ady, String[] zonas, int origen, int destino) {
        boolean[] visitado = new boolean[zonas.length];
        int[] padre = new int[zonas.length];
        Arrays.fill(padre, -1);

        Queue<Integer> cola = new LinkedList<>();
        visitado[origen] = true;
        cola.add(origen);

        while (!cola.isEmpty()) {
            int actual = cola.poll();
            if (actual == destino) break;

            for (Arista a : ady.get(actual)) {
                if (!visitado[a.destino]) {
                    visitado[a.destino] = true;
                    padre[a.destino] = actual;
                    cola.add(a.destino);
                }
            }
        }

        System.out.println("\n--- Resultado BFS (Menor cantidad de tramos) ---");
        mostrarRuta(ady, zonas, origen, destino, padre);
    }


    static void buscarAStar(ArrayList<LinkedList<Arista>> ady, String[] zonas, double[][] coord, int origen, int destino) {
        int n = zonas.length;
        double[] gCosto = new double[n];
        int[] padre = new int[n];
        boolean[] cerrado = new boolean[n];

        Arrays.fill(gCosto, Double.POSITIVE_INFINITY);
        Arrays.fill(padre, -1);

        PriorityQueue<Estado> cola = new PriorityQueue<>();
        gCosto[origen] = 0;
        cola.add(new Estado(origen, 0, heuristica(coord, origen, destino)));

        System.out.println("\n--- Resultado A* (Ruta optima por distancia + heuristica) ---");
        while (!cola.isEmpty()) {
            Estado actual = cola.poll();
            if (cerrado[actual.nodo]) continue;
            cerrado[actual.nodo] = true;

            System.out.printf("Visitando %-7s | g(n)=%.1f km | h(n)=%.2f km | f(n)=%.2f%n",
                    zonas[actual.nodo], actual.g, heuristica(coord, actual.nodo, destino), actual.f);

            if (actual.nodo == destino) break;

            for (Arista a : ady.get(actual.nodo)) {
                if (cerrado[a.destino]) continue;

                double nuevoG = gCosto[actual.nodo] + a.pesoKm;
                if (nuevoG < gCosto[a.destino]) {
                    gCosto[a.destino] = nuevoG;
                    padre[a.destino] = actual.nodo;
                    double f = nuevoG + heuristica(coord, a.destino, destino);
                    cola.add(new Estado(a.destino, nuevoG, f));
                }
            }
        }

        mostrarRuta(ady, zonas, origen, destino, padre);
    }

    static void mostrarRuta(ArrayList<LinkedList<Arista>> ady, String[] zonas, int origen, int destino, int[] padre) {
        if (padre[destino] == -1 && origen != destino) {
            System.out.println("No existe ruta disponible.");
            return;
        }

        ArrayList<Integer> camino = new ArrayList<>();
        for (int v = destino; v != -1; v = padre[v]) {
            camino.add(v);
        }
        Collections.reverse(camino);

        int kmTotales = 0;
        for (int i = 0; i < camino.size(); i++) {
            System.out.print(zonas[camino.get(i)]);
            if (i < camino.size() - 1) {
                System.out.print(" -> ");
                kmTotales += obtenerPeso(ady, camino.get(i), camino.get(i + 1));
            }
        }
        System.out.println("\nTramos: " + (camino.size() - 1) + " | Distancia total: " + kmTotales + " km");
    }

    static int obtenerPeso(ArrayList<LinkedList<Arista>> ady, int u, int v) {
        for (Arista a : ady.get(u)) {
            if (a.destino == v) return a.pesoKm;
        }
        return 0;
    }

    public static void main(String[] args) {
        String[] zonas = {"Centro", "Norte", "Sur", "Este", "Oeste"};


        double[][] coord = {
                {0, 0},
                {0, 3},
                {0, -5},
                {4, 0},
                {-3, 2}
        };

        ArrayList<LinkedList<Arista>> ady = new ArrayList<>();
        for (int i = 0; i < zonas.length; i++) {
            ady.add(new LinkedList<Arista>());
        }

        // Rutas urbanas (en km)
        conectar(ady, 0, 1, 4);
        conectar(ady, 0, 2, 9);
        conectar(ady, 0, 3, 7);
        conectar(ady, 0, 4, 12);
        conectar(ady, 1, 3, 6);
        conectar(ady, 1, 4, 4);
        conectar(ady, 2, 3, 7);
        conectar(ady, 2, 4, 8);

        System.out.println("=== LISTA DE ADYACENCIA DEL CAMPUS / RED URBANA ===");
        for (int i = 0; i < zonas.length; i++) {
            System.out.println(i + " (" + zonas[i] + ") -> " + ady.get(i));
        }
        System.out.println("Grado del nodo Centro: " + ady.get(0).size());

        System.out.println("\n=== CONSULTA DE RUTA: CENTRO (0) -> OESTE (4) ===");
        buscarBFS(ady, zonas, 0, 4);
        buscarAStar(ady, zonas, coord, 0, 4);
    }
}