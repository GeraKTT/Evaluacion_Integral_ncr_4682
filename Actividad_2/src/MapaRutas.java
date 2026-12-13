import java.util.Arrays;

public class MapaRutas {

    private final String[] zonas = {"Centro", "Norte", "Sur", "Este", "Oeste"};
    private final int[][] distancias = {
            {0, 4, 6, 5, 7},
            {4, 0, 9, 6, 8},
            {6, 9, 0, 7, 5},
            {5, 6, 7, 0, 10},
            {7, 8, 5, 10, 0}
    };

    public void mostrarMatriz() {
        for (int i = 0; i < distancias.length; i++) {
            System.out.print(zonas[i] + ": ");
            for (int j = 0; j < distancias[i].length; j++) {
                System.out.print(distancias[i][j] + " ");
            }
            System.out.println();
        }
    }

    public int obtenerDistancia(int origen, int destino) {
        return distancias[origen][destino];
    }

    public int buscarIndiceZona(String nombreZona) {
        for (int i = 0; i < zonas.length; i++) {
            if (zonas[i].equalsIgnoreCase(nombreZona)) {
                return i;
            }
        }
        return -1;
    }

    public int[] ordenarBurbuja(int[] datos) {
        int[] copia = Arrays.copyOf(datos, datos.length);
        for (int i = 0; i < copia.length - 1; i++) {
            boolean huboCambio = false;
            for (int j = 0; j < copia.length - 1 - i; j++) {
                if (copia[j] > copia[j + 1]) {
                    int temp = copia[j];
                    copia[j] = copia[j + 1];
                    copia[j + 1] = temp;
                    huboCambio = true;
                }
            }
            if (!huboCambio) {
                break;
            }
        }
        return copia;
    }

    public void estadisticasRutas() {
        int cantidad = 0;
        int suma = 0;
        int mayor = 0;

        for (int i = 0; i < distancias.length; i++) {
            for (int j = 0; j < distancias[i].length; j++) {
                if (i != j && distancias[i][j] > 0) {
                    cantidad++;
                    suma += distancias[i][j];
                    if (distancias[i][j] > mayor) {
                        mayor = distancias[i][j];
                    }
                }
            }
        }
        double promedio = cantidad > 0 ? (double) suma / cantidad : 0.0;
        System.out.println("Rutas: " + cantidad + " | Suma km: " + suma
                + " | Promedio: " + promedio + " | Mayor km: " + mayor);
    }

    public String[] getZonas() {
        return zonas;
    }

    public int[][] getDistancias() {
        return distancias;
    }
}