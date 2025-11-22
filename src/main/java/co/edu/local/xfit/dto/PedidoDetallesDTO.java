package co.edu.local.xfit.dto;


import co.edu.local.xfit.model.Pedido;
import co.edu.local.xfit.model.Producto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class PedidoDetallesDTO {

	private Long id;

    private Pedido pedido;

    private Producto producto;

    private String talla;

    private double precioUnitario;

    private int cantidad;

    private double subtotal;
}
