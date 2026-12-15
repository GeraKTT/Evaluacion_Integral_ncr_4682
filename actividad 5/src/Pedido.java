public class Pedido {
    public int id;
    public String cliente;
    public int zonaDestino;
    public int distanciaKm;

    public Pedido(int id, String cliente, int zonaDestino, int distanciaKm) {
        this.id = id;
        this.cliente = cliente;
        this.zonaDestino = zonaDestino;
        this.distanciaKm = distanciaKm;
    }

    @Override
    public String toString() {
        return "Pedido{id=" + id + ", cliente='" + cliente
                + "', zona=" + zonaDestino
                + ", km=" + distanciaKm + "}";
    }
}