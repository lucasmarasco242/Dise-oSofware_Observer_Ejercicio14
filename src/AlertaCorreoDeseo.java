public class AlertaCorreoDeseo implements ObservadorPrecio {
    private String correo;

    public AlertaCorreoDeseo(String correo) {
        this.correo = correo;
    }

    public void alBajarPrecio(String producto, double precioAnterior, double precioNuevo, double porcentajeRebaja) {
        System.out.println("[CORREO -> " + correo + "] '" + producto + "' bajó de $" + precioAnterior + " a $" + precioNuevo + " (" + porcentajeRebaja + "% de rebaja)");
    }
}