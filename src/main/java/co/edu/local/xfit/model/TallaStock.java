package co.edu.local.xfit.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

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
 * Representa la disponibilidad de una talla específica para un producto dentro del
 * inventario de la tienda XFit.
 *
 * <p>
 * La entidad {@code TallaStock} permite gestionar cuántas unidades de una talla
 * (por ejemplo S, M, L, XL) están disponibles para un {@link Producto}. De esta forma,
 * se maneja el control de inventario de manera detallada por variación del producto.
 * </p>
 *
 * <p>
 * Mapeos:
 * <ul>
 *   <li>Se almacena en la tabla {@code tallaStock}.</li>
 *   <li>Está asociada a un {@link Producto} mediante una relación Many-to-One.</li>
 * </ul>
 * </p>
 *
 * <p>
 * El producto asociado se ignora en serializaciones JSON mediante {@link JsonIgnore},
 * para evitar ciclos infinitos en respuestas API.
 * </p>
 *
 * <p>
 * Esta clase es fundamental para manejar el inventario de tallas y evitar ventas
 * de productos sin disponibilidad.
 * </p>
 * 
 * @author Miguel Medina Diaz
 * @version 1.0
 */
@Entity
@Table(name = "tallaStock")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class TallaStock {

	/**
     * Identificador único del registro de stock por talla (clave primaria).
     */
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

	/**
     * Nombre o código de la talla del producto.
     * <p>
     * Ejemplos: "S", "M", "L", "XL", "36", "38".
     * No puede ser nulo y tiene un máximo de 20 caracteres.
     * </p>
     */
    @Column(name = "talla", nullable = false, length = 20)
    private String talla;

    /**
     * Cantidad disponible en inventario de la talla especificada.
     * <p>
     * No puede ser nulo y tiene valor predeterminado 0.
     * </p>
     */
    @Column(nullable = false)
    private Integer stock = 0;

    /**
     * Producto al que pertenece esta variación de talla.
     * <p>
     * Relación Many-to-One obligatoria.
     * Se ignora en JSON para evitar recursividad.
     * </p>
     */
    @ManyToOne
    @JoinColumn(name = "producto_id", nullable = false)
    @JsonIgnore
    private Producto producto;

    /**
     * Constructor personalizado para crear objetos {@code TallaStock}.
     *
     * @param talla    talla del producto
     * @param stock    cantidad disponible
     * @param producto producto asociado
     */
	public TallaStock(String talla, Integer stock, Producto producto) {
		super();
		this.talla = talla;
		this.stock = stock;
		this.producto = producto;
	}
    
    
}
