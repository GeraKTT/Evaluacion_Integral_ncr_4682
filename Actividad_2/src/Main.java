import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        MapaRutas mapa = new MapaRutas();

        System.out.println("=== Vector y matriz de distancias ===");
        mapa.mostrarMatriz();
        mapa.estadisticasRutas();

        int idxCentro = mapa.buscarIndiceZona("Centro");
        int idxEste = mapa.buscarIndiceZona("Este");
        System.out.println("Distancia Centro -> Este: " + mapa.obtenerDistancia(idxCentro, idxEste) + " km");
        System.out.println("Orden burbuja desde Centro: " + Arrays.toString(mapa.ordenarBurbuja(mapa.getDistancias()[idxCentro])));
    }
}