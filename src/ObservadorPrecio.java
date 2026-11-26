public interface ObservadorPrecio {
    void alBajarPrecio(String producto, double precioAnterior, double precioNuevo, double porcentajeRebaja);
}