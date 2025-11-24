package co.edu.local.xfit.dto;


import co.edu.local.xfit.model.Producto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data Transfer Object (DTO) que representa la información de una talla y su
 * cantidad disponible (stock) asociada a un producto específico.
 *
 * <p>Este DTO permite transportar datos relacionados con la gestión de inventario
 * de tallas sin exponer directamente la entidad del modelo. Es utilizado en
 * operaciones de creación, actualización y visualización de información de stock.</p>
 *
 * <p>Anotaciones Lombok utilizadas:</p>
 * <ul>
 *     <li>{@code @Data}: Genera los métodos getters, setters, equals, hashCode y toString.</li>
 *     <li>{@code @AllArgsConstructor}: Genera un constructor con todos los atributos.</li>
 *     <li>{@code @NoArgsConstructor}: Genera un constructor vacío.</li>
 * </ul>
 *
 * @author Miguel
 * @version 1.0
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class TallaStockDTO {

	/**
     * Identificador único del registro de talla-stock.
     */
	private Long id;

	/**
     * Nombre o código de la talla (por ejemplo: S, M, L, XL).
     */
    private String talla;

    /**
     * Cantidad disponible de esta talla en inventario.
     * <p>Por defecto inicia en 0 si no se especifica un valor.</p>
     */
    private Integer stock = 0;

    /**
     * Producto al cual pertenece este registro de talla-stock.
     * <p>Establece la relación entre la talla y el producto correspondiente.</p>
     */
    private Producto producto;
}
