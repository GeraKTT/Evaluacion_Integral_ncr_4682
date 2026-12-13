public class Main {
    public static void main(String[] args) {
        Pedido p1 = new Pedido(10, "Ana", 1, 4);
        Pedido p2 = new Pedido(5, "Luis", 2, 9);
        Pedido p3 = new Pedido(18, "Elena", 3, 7);

        System.out.println("=== Lista simplemente enlazada ===");
        ListaSimplePedidos simple = new ListaSimplePedidos();
        simple.agregarPedido(p1);
        simple.agregarPedido(p2);
        simple.agregarPedido(p3);
        System.out.println("Intento duplicado id 10: " + simple.agregarPedido(new Pedido(10, "Duplicado", 1, 4)));
        simple.recorrer();
        System.out.println("Buscar id 18: " + simple.buscarPorId(18));
        System.out.println("Eliminar id 18: " + simple.eliminarPorId(18));
        simple.recorrer();

        System.out.println("=== Lista doblemente enlazada ===");
        ListaDoblePedidos doble = new ListaDoblePedidos();
        doble.agregarPedido(p1);
        doble.agregarPedido(p2);
        doble.agregarPedido(p3);
        System.out.println("Intento duplicado id 5: " + doble.agregarPedido(new Pedido(5, "Duplicado", 2, 9)));
        doble.recorrerAdelante();
        doble.recorrerAtras();

        System.out.println("Buscar id 5: " + doble.buscarPorId(5));
        System.out.println("Eliminar id 5: " + doble.eliminarPorId(5));
        System.out.println("Tras eliminar id 5:");
        doble.recorrerAdelante();
    }
}