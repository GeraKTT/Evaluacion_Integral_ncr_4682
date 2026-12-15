public class Ejercicio_7 {

    static class Nodo {
        String atributo;
        String texto;
        Nodo izquierda;
        Nodo derecha;


        Nodo(String atributo, String texto) {
            this.atributo = atributo;
            this.texto = texto;
        }


        Nodo(String decisionFinal) {
            this.atributo = null;
            this.texto = decisionFinal;
        }
    }

    static int contarHojas(Nodo nodo) {
        if (nodo == null) return 0;
        if (nodo.izquierda == null && nodo.derecha == null) return 1;
        return contarHojas(nodo.izquierda) + contarHojas(nodo.derecha);
    }

    static int altura(Nodo nodo) {
        if (nodo == null) return -1;
        return 1 + Math.max(altura(nodo.izquierda), altura(nodo.derecha));
    }

    static void preorden(Nodo nodo, int nivel, String rama) {
        if (nodo == null) return;
        for (int i = 0; i < nivel; i++) {
            System.out.print("  ");
        }
        System.out.println(rama + " " + nodo.texto);
        preorden(nodo.izquierda, nivel + 1, "[Si]");
        preorden(nodo.derecha, nivel + 1, "[No]");
    }

    static String evaluarPedido(Nodo raiz, int id, String cliente, String zona, int distanciaKm, boolean esVip, boolean esHoraPunta) {
        System.out.println("\nPedido #" + id + " | Cliente: " + cliente
                + " | Zona: " + zona + " (" + distanciaKm + " km)"
                + " | VIP: " + (esVip ? "Si" : "No")
                + " | Hora punta: " + (esHoraPunta ? "Si" : "No"));

        Nodo actual = raiz;
        while (actual.izquierda != null || actual.derecha != null) {
            boolean cumple = false;
            if (actual.atributo.equals("esVip")) {
                cumple = esVip;
            } else if (actual.atributo.equals("distanciaKm")) {
                cumple = distanciaKm <= 8;
            } else if (actual.atributo.equals("esHoraPunta")) {
                cumple = esHoraPunta;
            }

            System.out.println("  -> " + actual.texto + " => " + (cumple ? "Si" : "No"));
            actual = cumple ? actual.izquierda : actual.derecha;
        }

        System.out.println("  => DECISION FINAL: " + actual.texto);
        return actual.texto;
    }

    public static void main(String[] args) {

        Nodo raiz = new Nodo("esVip", "El pedido es VIP?");

        raiz.izquierda = new Nodo("distanciaKm", "Distancia <= 8 km?");
        raiz.izquierda.izquierda = new Nodo("PRIORIDAD CRITICA: Moto Express + Ruta optima A*");
        raiz.izquierda.derecha = new Nodo("PRIORIDAD ALTA: Envio preferente + Ruta optima A*");

        raiz.derecha = new Nodo("esHoraPunta", "Ingreso en hora punta?");
        raiz.derecha.izquierda = new Nodo("distanciaKm", "Distancia <= 8 km?");
        raiz.derecha.izquierda.izquierda = new Nodo("PRIORIDAD MEDIA-ALTA: Lote de reparto rapido por zona");
        raiz.derecha.izquierda.derecha = new Nodo("PRIORIDAD PROGRAMADA: Consolidar en furgoneta de ruta optimizada");
        raiz.derecha.derecha = new Nodo("PRIORIDAD ESTANDAR: Atender en orden de llegada (Cola FIFO)");

        System.out.println("=== RECORRIDO PREORDEN DEL ARBOL DE DECISION ===");
        preorden(raiz, 0, "[Raiz]");

        System.out.println("\nCantidad de nodos hoja (decisiones): " + contarHojas(raiz));
        System.out.println("Altura del arbol: " + altura(raiz));

        System.out.println("\n=== PRUEBAS DE CLASIFICACION DE PEDIDOS ===");
        evaluarPedido(raiz, 10, "Ana", "Norte", 4, true, true);
        evaluarPedido(raiz, 5, "Luis", "Sur", 9, true, true);
        evaluarPedido(raiz, 18, "Elena", "Este", 7, false, true);
        evaluarPedido(raiz, 22, "Maria", "Oeste", 12, false, true);
        evaluarPedido(raiz, 30, "Jorge", "Norte", 4, false, false);
    }
}