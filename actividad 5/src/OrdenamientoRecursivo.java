public class OrdenamientoRecursivo {

    public static void quickSort(Pedido[] pedidos, int inicio, int fin) {

        // Caso base
        if (inicio >= fin) {
            return;
        }

        int pivote = particion(pedidos, inicio, fin);

        // Llamadas recursivas
        quickSort(pedidos, inicio, pivote - 1);
        quickSort(pedidos, pivote + 1, fin);
    }

    private static int particion(Pedido[] pedidos, int inicio, int fin) {

        int pivote = pedidos[fin].distanciaKm;
        int i = inicio - 1;

        for (int j = inicio; j < fin; j++) {

            if (pedidos[j].distanciaKm <= pivote) {
                i++;

                Pedido temporal = pedidos[i];
                pedidos[i] = pedidos[j];
                pedidos[j] = temporal;
            }
        }

        Pedido temporal = pedidos[i + 1];
        pedidos[i + 1] = pedidos[fin];
        pedidos[fin] = temporal;

        return i + 1;
    }
}