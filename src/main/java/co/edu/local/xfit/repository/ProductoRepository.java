package co.edu.local.xfit.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.edu.local.xfit.model.Producto;
import co.edu.local.xfit.model.Subcategoria;

/**
 * Repositorio para la entidad {@link Producto}.
 *
 * <p>Proporciona acceso a operaciones CRUD y consultas personalizadas para la 
 * gestión de productos dentro del sistema XFit. Al extender {@link JpaRepository},
 * permite interactuar con la base de datos sin necesidad de escribir consultas SQL
 * manuales.</p>
 *
 * <p>La entidad {@code Producto} representa los artículos disponibles en la tienda,
 * incluyendo su nombre, descripción, precio, stock por tallas, visibilidad
 * y la subcategoría correspondiente.</p>
 *
 * <h3>Consultas personalizadas:</h3>
 * <ul>
 *   <li>{@link #findByNombre(String)}: Obtiene un producto según su nombre.</li>
 *   <li>{@link #existsByNombreAndSubcategoria(String, Subcategoria)}: Verifica si 
 *       existe un producto con un nombre específico dentro de una subcategoría determinada.</li>
 * </ul>
 *
 * @author Miguel Medina Diaz
 * @version 1.0
 */
@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long>{

	 /**
     * Busca un producto por su nombre.
     *
     * @param nombre el nombre del producto que se desea buscar.
     * @return el producto encontrado, o {@code null} si no existe.
     */
	public Producto findByNombre(String nombre);
	
	/**
     * Verifica si existe un producto con el nombre y la subcategoría especificados.
     *
     * <p>Este método es útil para garantizar que no se registren productos duplicados
     * dentro de la misma subcategoría, teniendo en cuenta la restricción de unicidad
     * definida en la entidad {@code Producto}.</p>
     *
     * @param nombre el nombre del producto a verificar.
     * @param subcategoria la subcategoría en la que se debe buscar.
     * @return {@code true} si existe un producto con ese nombre en la subcategoría,
     *         {@code false} en caso contrario.
     */
	boolean existsByNombreAndSubcategoria(String nombre, Subcategoria subcategoria);
}
