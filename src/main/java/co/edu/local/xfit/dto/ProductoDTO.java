package co.edu.local.xfit.dto;

import java.math.BigDecimal;
import java.util.List;

import co.edu.local.xfit.model.TallaStock;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;



/**
 * Data Transfer Object (DTO) que representa un producto dentro del sistema.
 * Este objeto es utilizado para transportar información desde y hacia la capa
 * de presentación sin exponer directamente la entidad del modelo.
 *
 * <p>Incluye datos esenciales como el nombre del producto, su descripción,
 * precio, imagen asociada, visibilidad, subcategoría y las tallas disponibles
 * con su respectivo stock.</p>
 *
 * <p>Anotaciones Lombok utilizadas:</p>
 * <ul>
 *     <li>{@code @Data}: Genera getters, setters, equals(), hashCode() y toString().</li>
 *     <li>{@code @AllArgsConstructor}: Constructor con todos los campos.</li>
 *     <li>{@code @NoArgsConstructor}: Constructor vacío.</li>
 * </ul>
 *
 * @author Miguel Medina Diaz
 * @version 1.0
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductoDTO {

	/**
     * Identificador único del producto.
     */
	private Long id;

	/**
     * Nombre del producto.
     * <p>Debe ser único y representativo del artículo.</p>
     */
    private String nombre;

    /**
     * Descripción detallada del producto.
     * <p>Incluye características importantes relevantes para el cliente.</p>
     */
    private String descripcion;

    /**
     * Precio del producto.
     * <p>Representado como {@link BigDecimal} para evitar problemas de precisión.</p>
     */
    private BigDecimal precio;

    /**
     * URL de la imagen asociada al producto.
     * <p>Apunta a un recurso almacenado localmente o en un servicio externo.</p>
     */
    private String imageUrl;

    /**
     * Indica si el producto es visible para los usuarios en la tienda.
     * <p>Por defecto es {@code true}.</p>
     */
    private Boolean visible = true;

    /**
     * Identificador de la subcategoría a la que pertenece el producto.
     */
    private Long subcategoria;

    /**
     * Lista de tallas disponibles del producto, incluyendo su nivel de stock.
     */
    private List<TallaStock> tallas;

    /**
     * Constructor para crear un producto con todos los campos excepto el identificador.
     *
     * @param nombre nombre del producto
     * @param descripcion descripción del producto
     * @param precio precio del producto
     * @param imageUrl URL de la imagen del producto
     * @param subcategoria identificador de la subcategoría del producto
     * @param tallas lista de tallas disponibles con su stock
     */
	public ProductoDTO(String nombre, String descripcion, BigDecimal precio, String imageUrl, Long subcategoria,
			List<TallaStock> tallas) {
		super();
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.precio = precio;
		this.imageUrl = imageUrl;
		this.subcategoria = subcategoria;
		this.tallas = tallas;
	}

	/**
     * Constructor alternativo utilizado para registrar productos con información básica.
     *
     * @param nombre nombre del producto
     * @param subcategoria identificador de la subcategoría asociada
     * @param precio precio del producto
     * @param descripcion descripción del producto
     */
	public ProductoDTO(String nombre, Long subcategoria, BigDecimal precio, String descripcion) {
		super();
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.precio = precio;
		this.subcategoria = subcategoria;
	}
	
	
	
    
	
}
