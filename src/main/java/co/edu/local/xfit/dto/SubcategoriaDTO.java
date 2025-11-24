package co.edu.local.xfit.dto;

import java.util.List;

import co.edu.local.xfit.model.Categoria;
import co.edu.local.xfit.model.Producto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data Transfer Object (DTO) que representa una subcategoría dentro del sistema.
 * Este DTO se utiliza para transportar datos relacionados con la organización 
 * de los productos sin exponer directamente la entidad del modelo.
 *
 * <p>Incluye información básica como el identificador de la subcategoría,
 * su nombre, la categoría a la que pertenece y la lista de productos
 * asociados.</p>
 *
 * <p>Anotaciones Lombok utilizadas:</p>
 * <ul>
 *     <li>{@code @Data}: Genera métodos getters, setters, equals, hashCode y toString.</li>
 *     <li>{@code @NoArgsConstructor}: Genera constructor vacío.</li>
 *     <li>{@code @AllArgsConstructor}: Genera constructor con todos los atributos.</li>
 * </ul>
 *
 * @author Miguel Medina Diaz
 * @version 1.0
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SubcategoriaDTO {
	
	/**
     * Identificador único de la subcategoría.
     */
    private Long id;

    
    /**
     * Nombre de la subcategoría.
     * <p>Debe ser representativo del tipo de productos que agrupa.</p>
     */
    private String nombre;

    
    /**
     * Categoría a la que pertenece esta subcategoría.
     * <p>Representa la relación jerárquica dentro del catálogo.</p>
     */
    private Categoria categoria;

    /**
     * Lista de productos asociados a esta subcategoría.
     * <p>Incluye únicamente los productos pertenecientes a ella.</p>
     */
    private List<Producto> products;
}
