public class AvisoPanelWeb implements ObservadorPrecio {
    private String usuario;

    public AvisoPanelWeb(String usuario) {
        this.usuario = usuario;
    }

    public void alBajarPrecio(String producto, double precioAnterior, double precioNuevo, double porcentajeRebaja) {
        System.out.println("[PANEL WEB -> " + usuario + "] Oferta en '" + producto + "': $" + precioNuevo + " (-" + porcentajeRebaja + "%)");
    }
}