package co.edu.local.xfit.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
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
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Representa una subcategoría dentro del sistema de productos de la tienda XFit.
 *
 * <p>
 * La entidad {@code Subcategoria} permite organizar los productos en grupos
 * específicos que dependen de una {@link Categoria} principal. Ejemplos de subcategorías
 * pueden ser: "Superior", "Inferior", "Calzado", etc.
 * </p>
 *
 * <p>
 * Mapeos:
 * <ul>
 *   <li>Se almacena en la tabla {@code subcategorias}.</li>
 *   <li>Está asociada a una {@link Categoria} mediante una relación Many-to-One.</li>
 *   <li>Posee una lista de {@link Producto} asociados por la relación One-to-Many
 *       (campo {@code products}).</li>
 * </ul>
 * </p>
 *
 * <p>
 * Además, los productos están anotados con {@link JsonIgnore} para evitar
 * recursividad en serializaciones JSON.
 * </p>
 * 
 * <p>
 * Esta clase se utiliza para estructurar el catálogo de productos de la tienda
 * de manera organizada, permitiendo búsquedas y clasificaciones eficientes.
 * </p>
 * 
 * @author Miguel Medina Diaz
 * @version 1.0
 */
@Entity
@Table(name = "subcategorias")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Subcategoria {
	
	/**
     * Identificador único de la subcategoría (clave primaria).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nombre de la subcategoría.
     * <p>
     * No puede ser nulo y tiene un límite de 50 caracteres.
     * </p>
     */
    @Column(nullable = false, length = 50)
    private String nombre;

    /**
     * Categoría principal a la que pertenece esta subcategoría.
     * <p>
     * Relación Many-to-One obligatoria.
     * </p>
     */
    @ManyToOne
    @JoinColumn(name = "categoria_id", nullable = false)
    private Categoria categoria;

    /**
     * Lista de productos asociados a esta subcategoría.
     * <p>
     * Esta relación es One-to-Many con eliminación en cascada.
     * Se ignora en JSON para prevenir ciclos infinitos.
     * </p>
     */
    @OneToMany(mappedBy = "subcategoria", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Producto> products;
}
