import java.util.LinkedList;
import java.util.Queue;

public class ColaPedidos {

    private final Queue<Pedido> cola = new LinkedList<>();

    public void agregarPedido(Pedido pedido) {
        cola.offer(pedido);
        System.out.println("Pedido agregado: " + pedido);
    }

    public Pedido atenderPedido() {
        if (cola.isEmpty()) {
            System.out.println("No hay pedidos pendientes.");
            return null;
        }

        Pedido pedido = cola.poll();
        System.out.println("Pedido atendido: " + pedido);
        return pedido;
    }

    public Pedido consultarSiguiente() {
        return cola.peek();
    }

    public void mostrarPendientes() {
        System.out.println("=== Pedidos pendientes ===");

        for (Pedido pedido : cola) {
            System.out.println(pedido);
        }
    }

    public boolean estaVacia() {
        return cola.isEmpty();
    }
}