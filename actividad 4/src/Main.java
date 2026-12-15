public class Main {
    public static void main(String[] args) {

        ColaPedidos cola = new ColaPedidos();
        PilaPedidos pila = new PilaPedidos();

        Pedido p1 = new Pedido(10, "Ana", 1, 4);
        Pedido p2 = new Pedido(5, "Luis", 2, 9);
        Pedido p3 = new Pedido(18, "Elena", 3, 7);

        // ACTIVIDAD 4
        System.out.println("=== ACTIVIDAD 4: LIFO Y FIFO ===");

        System.out.println("\n--- Registro de pedidos ---");
        cola.agregarPedido(p1);
        cola.agregarPedido(p2);
        cola.agregarPedido(p3);

        System.out.println();
        cola.mostrarPendientes();

        System.out.println("\n--- Atencion de pedidos FIFO ---");

        while (!cola.estaVacia()) {
            Pedido atendido = cola.atenderPedido();
            pila.registrarAtendido(atendido);
        }

        System.out.println();
        pila.mostrarHistorial();

        System.out.println("\n--- Deshacer ultima atencion LIFO ---");

        Pedido recuperado = pila.deshacerUltimo();

        if (recuperado != null) {
            cola.agregarPedido(recuperado);
        }

        System.out.println();
        pila.mostrarHistorial();

        System.out.println();
        cola.mostrarPendientes();

        // ACTIVIDAD 5
        System.out.println("\n========================================");
        System.out.println("=== ACTIVIDAD 5: RECURSIVIDAD ===");
        System.out.println("========================================");

        Pedido[] pedidos = {p1, p2, p3};

        System.out.println("\n--- Pedidos originales ---");

        for (Pedido pedido : pedidos) {
            System.out.println(pedido);
        }

        System.out.println("\n--- Suma recursiva de distancias ---");

        int total = RecursividadPedidos.sumarDistancias(pedidos, 0);

        System.out.println("Distancia total: " + total + " km");

        System.out.println("\n--- Ordenamiento recursivo QuickSort ---");

        OrdenamientoRecursivo.quickSort(
                pedidos, 0, pedidos.length - 1
        );

        System.out.println("Pedidos ordenados por distancia:");

        for (Pedido pedido : pedidos) {
            System.out.println(pedido);
        }

        System.out.println("\n=== FIN DEL PROGRAMA ===");
    }
}