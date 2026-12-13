public class ListaDoblePedidos {

    private static class NodoDoble {
        Pedido dato;
        NodoDoble anterior;
        NodoDoble siguiente;

        NodoDoble(Pedido dato) {
            this.dato = dato;
        }
    }

    private NodoDoble cabeza;
    private NodoDoble cola;

    public boolean agregarPedido(Pedido nuevo) {
        if (nuevo == null || buscarPorId(nuevo.id) != null) {
            return false;
        }
        NodoDoble nodo = new NodoDoble(nuevo);
        if (cabeza == null) {
            cabeza = cola = nodo;
        } else {
            cola.siguiente = nodo;
            nodo.anterior = cola;
            cola = nodo;
        }
        return true;
    }

    public Pedido buscarPorId(int id) {
        NodoDoble actual = cabeza;
        while (actual != null) {
            if (actual.dato.id == id) {
                return actual.dato;
            }
            actual = actual.siguiente;
        }
        return null;
    }

    public boolean eliminarPorId(int id) {
        NodoDoble actual = cabeza;
        while (actual != null) {
            if (actual.dato.id == id) {
                if (actual.anterior != null) {
                    actual.anterior.siguiente = actual.siguiente;
                } else {
                    cabeza = actual.siguiente;
                }

                if (actual.siguiente != null) {
                    actual.siguiente.anterior = actual.anterior;
                } else {
                    cola = actual.anterior;
                }
                return true;
            }
            actual = actual.siguiente;
        }
        return false;
    }

    public void recorrerAdelante() {
        if (cabeza == null) {
            System.out.println("  Lista doble vacia.");
            return;
        }
        NodoDoble actual = cabeza;
        while (actual != null) {
            System.out.println("  [Doble - adelante] " + actual.dato);
            actual = actual.siguiente;
        }
    }

    public void recorrerAtras() {
        if (cola == null) {
            System.out.println("  Lista doble vacia.");
            return;
        }
        NodoDoble actual = cola;
        while (actual != null) {
            System.out.println("  [Doble - atras] " + actual.dato);
            actual = actual.anterior;
        }
    }
}