package co.edu.local.xfit.dto;

import java.util.List;

import co.edu.local.xfit.model.Subcategoria;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Representa un Data Transfer Object (DTO) para la entidad {@code Categoria}.
 * <p>
 * Esta clase se utiliza para transportar información de categorías dentro de la
 * aplicación, especialmente entre las capas de servicio, controlador y la vista.
 * Un objeto {@code CategoriaDTO} contiene los datos básicos de una categoría,
 * incluyendo su identificador, nombre y la lista de subcategorías asociadas.
 * </p>
 *
 * <p>
 * Gracias a las anotaciones de Lombok:
 * <ul>
 *   <li>{@code @Data}: genera automáticamente getters, setters, toString(),
 *       equals() y hashCode().</li>
 *   <li>{@code @AllArgsConstructor}: genera un constructor con todos los atributos.</li>
 *   <li>{@code @NoArgsConstructor}: genera un constructor vacío.</li>
 * </ul>
 * </p>
 *
 * @author Miguel Medina Diaz
 * @version 1.0
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoriaDTO {

	/**
     * Identificador único de la categoría.
     * <p>
     * Se utiliza para diferenciar cada categoría dentro del sistema.
     * </p>
     */
	private Long id;

	/**
     * Nombre de la categoría.
     * <p>
     * Por ejemplo: "Hombres", "Mujeres", "Accesorios".
     * </p>
     */
    private String nombre;

    /**
     * Lista de subcategorías asociadas a esta categoría.
     * <p>
     * Cada categoría puede agrupar múltiples subcategorías, como "SUPERIOR",
     * "INFERIOR" o "CALZADO". Este atributo facilita la representación en la vista
     * y la manipulación en la lógica del negocio.
     * </p>
     */
    private List<Subcategoria> subcategorias;
	
}
