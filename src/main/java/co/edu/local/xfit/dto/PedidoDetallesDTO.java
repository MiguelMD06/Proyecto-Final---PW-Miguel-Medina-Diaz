package co.edu.local.xfit.dto;


import co.edu.local.xfit.model.Pedido;
import co.edu.local.xfit.model.Producto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data Transfer Object (DTO) que representa los detalles de un pedido dentro
 * del sistema. Este objeto se utiliza para transportar información relacionada
 * con los productos incluidos en un pedido, sus cantidades, tallas y valores
 * asociados.
 *
 * <p>
 * Esta clase permite encapsular y transferir datos entre las capas de la
 * aplicación, facilitando la comunicación entre controladores, servicios y vistas.
 * </p>
 *
 * <p>Anotaciones Lombok utilizadas:</p>
 * <ul>
 *   <li>{@code @Data}: genera getters, setters, equals(), hashCode() y toString().</li>
 *   <li>{@code @AllArgsConstructor}: genera un constructor con todos los campos.</li>
 *   <li>{@code @NoArgsConstructor}: genera un constructor vacío.</li>
 * </ul>
 *
 * @author Miguel Medina Diaz
 * @version 1.0
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PedidoDetallesDTO {
	/**
     * Identificador único del detalle del pedido.
     */
	private Long id;

	/**
     * Pedido al cual pertenece este detalle.
     * <p>
     * Este campo permite establecer la relación entre el detalle y el pedido
     * principal que lo contiene.
     * </p>
     */
    private Pedido pedido;

    /**
     * Producto asociado a este detalle de pedido.
     * <p>
     * Representa el artículo específico que el cliente está comprando dentro del pedido.
     * </p>
     */
    private Producto producto;

    /**
     * Talla seleccionada del producto.
     * <p>
     * Aplica especialmente para ropa o calzado. Ejemplos: "S", "M", "L", "XL", "38".
     * </p>
     */
    private String talla;

    /**
     * Precio unitario del producto al momento de realizar el pedido.
     * <p>
     * No necesariamente coincide con el precio actual del producto en catálogo.
     * </p>
     */
    private double precioUnitario;

    /**
     * Cantidad solicitada del producto.
     */
    private int cantidad;

    /**
     * Subtotal correspondiente a este detalle.
     * <p>
     * Se calcula típicamente como: {@code precioUnitario * cantidad}.
     * </p>
     */
    private double subtotal;
}
