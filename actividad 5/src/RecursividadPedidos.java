public class RecursividadPedidos {

    public static int sumarDistancias(Pedido[] pedidos, int indice) {

        // Caso base
        if (indice >= pedidos.length) {
            return 0;
        }

        // Llamada recursiva
        return pedidos[indice].distanciaKm
                + sumarDistancias(pedidos, indice + 1);
    }
}