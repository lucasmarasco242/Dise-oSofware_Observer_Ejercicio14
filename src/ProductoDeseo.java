public class ProductoDeseo {
    private String nombre;
    private double precio;
    private ObservadorPrecio[] observadores = new ObservadorPrecio[10];
    private int cantidad = 0;

    public ProductoDeseo(String nombre, double precioInicial) {
        this.nombre = nombre;
        this.precio = precioInicial > 0 ? precioInicial : 0.0;
    }

    public void suscribir(ObservadorPrecio observador) {
        if (observador == null || cantidad >= observadores.length) {
            return;
        }
        for (int i = 0; i < cantidad; i++) {
            if (observadores[i] == observador) {
                return;
            }
        }
        observadores[cantidad] = observador;
        cantidad++;
    }

    public void desuscribir(ObservadorPrecio observador) {
        for (int i = 0; i < cantidad; i++) {
            if (observadores[i] == observador) {
                for (int j = i; j < cantidad - 1; j++) {
                    observadores[j] = observadores[j + 1];
                }
                observadores[cantidad - 1] = null;
                cantidad--;
                return;
            }
        }
    }

    public void actualizarPrecio(double nuevoPrecio) {
        if (nuevoPrecio <= 0) {
            return;
        }
        double precioAnterior = this.precio;
        this.precio = nuevoPrecio;
        if (nuevoPrecio < precioAnterior && precioAnterior > 0) {
            double rebaja = ((precioAnterior - nuevoPrecio) / precioAnterior) * 100.0;
            notificar(precioAnterior, nuevoPrecio, rebaja);
        }
    }

    public double getPrecio() {
        return precio;
    }

    private void notificar(double precioAnterior, double precioNuevo, double porcentajeRebaja) {
        for (int i = 0; i < cantidad; i++) {
            observadores[i].alBajarPrecio(nombre, precioAnterior, precioNuevo, porcentajeRebaja);
        }
    }
}