package co.edu.local.xfit.dto;

import java.time.LocalDateTime;
import java.util.List;

import co.edu.local.xfit.model.PedidoDetalles;
import co.edu.local.xfit.model.Usuario;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data Transfer Object (DTO) que representa un pedido dentro del sistema.
 * Este objeto se utiliza para transferir información relacionada con los
 * pedidos realizados por los usuarios, incluyendo sus detalles, montos,
 * fechas de creación y actualización.
 *
 * <p>Su función principal es servir como contenedor de datos entre las capas
 * de la aplicación (controladores, servicios y vistas), sin exponer directamente
 * la entidad del modelo.</p>
 *
 * <p>Anotaciones Lombok utilizadas:</p>
 * <ul>
 *   <li>{@code @Data}: Genera automáticamente getters, setters, toString(),
 *       equals() y hashCode().</li>
 *   <li>{@code @AllArgsConstructor}: Crea un constructor con todos los campos.</li>
 *   <li>{@code @NoArgsConstructor}: Crea un constructor vacío.</li>
 * </ul>
 *
 * @author Miguel Medina Diaz
 * @version 1.0
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PedidoDTO {

	/**
     * Identificador único del pedido.
     */
	private Long id;

	/**
     * Usuario que realizó el pedido.
     * <p>
     * Representa al cliente asociado a la compra.
     * </p>
     */
	private Usuario usuario;

	/**
     * Total a pagar por el pedido.
     * <p>
     * Corresponde a la suma de los subtotales de los detalles del pedido.
     * </p>
     */
    private double total;

    /**
     * Fecha y hora en la que se creó el pedido.
     */
    private LocalDateTime fechaCreacion;
    /**
     * Fecha y hora de la última actualización del pedido.
     */
    private LocalDateTime fechaActualizacion;

    /**
     * Asigna automáticamente la fecha de creación y la fecha de actualización
     * antes de que el pedido sea persistido por primera vez.
     * <p>
     * Este método es útil cuando el DTO se utiliza como base para construir
     * la entidad correspondiente.
     * </p>
     */
    public void prePersist() {
        fechaCreacion = LocalDateTime.now();
        fechaActualizacion = LocalDateTime.now();
    }

    /**
     * Actualiza el campo {@code fechaActualizacion} con la fecha y hora actual.
     * <p>
     * Se recomienda invocar este método previo a una operación de actualización
     * del pedido.
     * </p>
     */
    public void preUpdate() {
        fechaActualizacion = LocalDateTime.now();
    }

    /**
     * Lista de elementos que conforman el pedido.
     * <p>
     * Cada elemento incluye información del producto, cantidad, talla y subtotal.
     * </p>
     */
    private List<PedidoDetalles> items;
    
    
}
