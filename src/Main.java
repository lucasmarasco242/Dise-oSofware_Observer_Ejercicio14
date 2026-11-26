public class Main {
    public static void main(String[] args) {
        ProductoDeseo producto = new ProductoDeseo("Teclado Mecánico", 100.0);

        ObservadorPrecio correo = new AlertaCorreoDeseo("cliente@correo.com");
        ObservadorPrecio panelWeb = new AvisoPanelWeb("Lucas");

        producto.suscribir(correo);
        producto.suscribir(panelWeb);

        producto.actualizarPrecio(110.0);
        producto.actualizarPrecio(85.0);
    }
}