import java.util.Stack;

public class PilaPedidos {

    private final Stack<Pedido> pila = new Stack<>();

    public void registrarAtendido(Pedido pedido) {
        if (pedido != null) {
            pila.push(pedido);
            System.out.println("Pedido registrado en historial: " + pedido);
        }
    }

    public Pedido deshacerUltimo() {
        if (pila.isEmpty()) {
            System.out.println("No hay pedidos en el historial.");
            return null;
        }

        Pedido pedido = pila.pop();
        System.out.println("Atencion deshecha: " + pedido);
        return pedido;
    }

    public Pedido consultarUltimo() {
        if (pila.isEmpty()) {
            return null;
        }

        return pila.peek();
    }

    public void mostrarHistorial() {
        System.out.println("=== Historial de pedidos atendidos ===");

        for (int i = pila.size() - 1; i >= 0; i--) {
            System.out.println(pila.get(i));
        }
    }

    public boolean estaVacia() {
        return pila.isEmpty();
    }
}