public class ListaSimplePedidos {

    private static class Nodo {
        Pedido dato;
        Nodo siguiente;

        Nodo(Pedido dato) {
            this.dato = dato;
        }
    }

    private Nodo cabeza;

    public boolean agregarPedido(Pedido nuevo) {
        if (nuevo == null || buscarPorId(nuevo.id) != null) {
            return false;
        }
        Nodo nodo = new Nodo(nuevo);
        nodo.siguiente = cabeza;
        cabeza = nodo;
        return true;
    }

    public Pedido buscarPorId(int id) {
        Nodo actual = cabeza;
        while (actual != null) {
            if (actual.dato.id == id) {
                return actual.dato;
            }
            actual = actual.siguiente;
        }
        return null;
    }

    public boolean eliminarPorId(int id) {
        if (cabeza == null) {
            return false;
        }
        if (cabeza.dato.id == id) {
            cabeza = cabeza.siguiente;
            return true;
        }
        Nodo actual = cabeza;
        while (actual.siguiente != null && actual.siguiente.dato.id != id) {
            actual = actual.siguiente;
        }
        if (actual.siguiente == null) {
            return false;
        }
        actual.siguiente = actual.siguiente.siguiente;
        return true;
    }

    public void recorrer() {
        if (cabeza == null) {
            System.out.println("  Lista simple vacia.");
            return;
        }
        Nodo actual = cabeza;
        while (actual != null) {
            System.out.println("  [Simple] " + actual.dato);
            actual = actual.siguiente;
        }
    }
}