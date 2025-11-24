package co.edu.local.xfit.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Representa un ítem individual dentro de un {@link Pedido}.
 * Cada instancia de {@code PedidoDetalles} corresponde a un producto adquirido,
 * incluyendo información como la talla seleccionada, precio unitario, cantidad
 * y subtotal calculado para el producto en cuestión.
 *
 * <p>Esta entidad se relaciona con:
 * <ul>
 *     <li>{@link Pedido}: el pedido al cual pertenece este detalle.</li>
 *     <li>{@link Producto}: el producto específico adquirido.</li>
 * </ul>
 *
 * Los valores monetarios se manejan con {@link BigDecimal} para garantizar
 * precisión en cálculos financieros.
 * 
 * @author Miguel Medina Diaz
 * @version 1.0
 */
@Entity
@Table(name = "pedido_detalles")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PedidoDetalles {

	/** Identificador único del detalle del pedido (clave primaria). */
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

	/**
     * Pedido al que pertenece este detalle.
     * Relación muchos-a-uno.
     */
    @ManyToOne
    @JoinColumn(name = "pedido_id", nullable = false)
    private Pedido pedido;

    /**
     * Producto asociado al detalle del pedido.
     * Relación muchos-a-uno.
     */
    @ManyToOne
    @JoinColumn(name = "producto_id", nullable = false)
    private Producto producto;

    /**
     * Identificador de la talla seleccionada para el producto.
     * Puede referenciar una entidad de tallas externa.
     */
    private Long talla;

    /**
     * Precio unitario del producto al momento de la compra.
     * Se almacena con una precisión de 10 dígitos y escala de 2 decimales.
     */
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precioUnitario;

    /** Cantidad comprada del producto. */
    @Column(nullable = false)
    private int cantidad;

    /**
     * Subtotal correspondiente al producto, calculado como:
     * {@code precioUnitario * cantidad}.
     * Se almacena con precisión de 12 dígitos y escala de 2 decimales.
     */
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal subtotal;
}
