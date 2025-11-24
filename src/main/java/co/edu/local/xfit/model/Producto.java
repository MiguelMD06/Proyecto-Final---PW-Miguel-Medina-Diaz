package co.edu.local.xfit.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Representa un producto disponible en la tienda XFit.
 * 
 * <p>La entidad {@code Producto} almacena toda la información relacionada
 * con un artículo comercializable, incluyendo nombre, descripción, precio,
 * imagen, visibilidad, y su asociación con una {@link Subcategoria}.
 * 
 * <p>Además, gestiona las tallas disponibles mediante la relación con
 * {@link TallaStock}, lo que permite manejar inventarios por talla.
 *
 * <p>La tabla cuenta con una restricción de unicidad que impide registrar
 * dos productos con el mismo nombre dentro de la misma subcategoría.
 *
 * <p>Relaciones:
 * <ul>
 *     <li>{@link Subcategoria}: cada producto pertenece a una subcategoría específica.</li>
 *     <li>{@link TallaStock}: cada producto puede tener múltiples registros de existencias por talla.</li>
 * </ul>
 * 
 * <p>Los precios se gestionan con {@link BigDecimal} para garantizar precisión
 * en operaciones financieras.
 *
 * @author Miguel Medina Diaz
 * @version 1.0
 */
@Entity
@Table(name = "productos", uniqueConstraints = @UniqueConstraint(columnNames = {"nombre", "subcategoria_id"}))
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Producto {

	/** Identificador único del producto (clave primaria). */
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

	/** Nombre del producto. Debe ser único dentro de su subcategoría. */
    @Column(nullable = false, length = 150)
    private String nombre;

    /** Descripción detallada del producto. Puede contener texto extenso. */
    @Column(columnDefinition = "TEXT")
    private String descripcion;

    /**
     * Precio del producto.
     * Se almacena con precisión de 10 dígitos y escala de 2 decimales.
     */
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    /** URL de la imagen asociada al producto. */
    private String imageUrl;

    /**
     * Indica si el producto es visible o si debe ocultarse del catálogo.
     * Por defecto su valor es {@code true}.
     */
    @Column(nullable = false)
    private Boolean visible = true;

    /**
     * Subcategoría a la que pertenece el producto.
     * Relación muchos-a-uno.
     */
    @ManyToOne
    @JoinColumn(name = "subcategoria_id", nullable = false)
    private Subcategoria subcategoria;

    /**
     * Lista de registros de inventario por talla asociados al producto.
     * Relación uno-a-muchos.
     * <p>
     * Usa:
     * <ul>
     *     <li>{@code cascade = CascadeType.ALL}: para persistir automáticamente tallas asociadas.</li>
     *     <li>{@code orphanRemoval = true}: para eliminar tallas sin producto asignado.</li>
     * </ul>
     */
    @OneToMany(mappedBy = "producto", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TallaStock> tallas = new ArrayList<>();

    /**
     * Constructor personalizado para crear un producto con información completa.
     *
     * @param nombre nombre del producto
     * @param descripcion descripción del producto
     * @param price precio del producto
     * @param imageUrl URL de imagen asociada
     * @param visible estado de visibilidad
     * @param subcategoria subcategoría a la que pertenece
     * @param tallas lista de tallas y existencias asociadas
     */
	public Producto(String nombre, String descripcion, BigDecimal price, String imageUrl, Boolean visible,
			Subcategoria subcategoria, List<TallaStock> tallas) {
		super();
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.price = price;
		this.imageUrl = imageUrl;
		this.visible = visible;
		this.subcategoria = subcategoria;
		this.tallas = tallas;
	}
	
    
	
}
