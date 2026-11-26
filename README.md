Ejercicio 14 - Sistema de Alertas de Precio en Lista de Deseos

Explicación del programa

En este ejercicio se implementó el patrón de diseño Observer para notificar por correo y panel web cuando el precio de un producto en lista de deseos disminuye, sin utilizar librerías externas ni imports.
El programa cuenta con:
- Una interfaz ObservadorPrecio con el método alBajarPrecio(String producto, double precioAnterior, double precioNuevo, double porcentajeRebaja).
- Dos clases observadoras (AlertaCorreoDeseo y AvisoPanelWeb) que muestran la rebaja recibida.
- Una clase ProductoDeseo que encapsula el precio, calcula el porcentaje de rebaja al bajar y notifica a los observadores suscritos.

Luego, dentro del método main, se crea un producto, se suscriben ambos observadores y se actualizan los precios.

Lógica utilizada

La lógica del programa consiste en:
- Encapsular el precio dentro de ProductoDeseo y modificarlo solo mediante actualizarPrecio.
- Comparar el nuevo precio con el anterior y calcular el porcentaje de rebaja únicamente cuando el precio baja.
- Notificar solo a los observadores vinculados a ese producto.

Resultado de la ejecución

La ejecución del programa muestra en la consola lo siguiente:
[CORREO -> cliente@correo.com] 'Teclado Mecánico' bajó de $110.0 a $85.0 (22.727272727272727% de rebaja)
[PANEL WEB -> Lucas] Oferta en 'Teclado Mecánico': $85.0 (-22.727272727272727%)

Captura de pantalla

<img width="888" height="181" alt="image" src="https://github.com/user-attachments/assets/d9251591-537a-4e1f-a274-66cda13479bb" />
