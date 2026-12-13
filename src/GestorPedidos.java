import java.util.Locale;

// TODO 3 (DIP): Recibir CanalNotificacion por constructor (inyeccion de dependencia) y usarlo en confirmar().
public class GestorPedidos {
    private final CanalNotificacion canal;

    public GestorPedidos(CanalNotificacion canal) {
        this.canal = canal;
    }

    public String confirmar(String codigoPedido, MetodoEnvio envio, double pesoKg) {
        double tarifa = envio.calcularTarifa(pesoKg);
        String detalle = codigoPedido + " (" + envio.getNombre() + ", $"
                + String.format(Locale.US, "%.2f", tarifa) + ")";
        return canal.notificar(detalle);
    }
}
