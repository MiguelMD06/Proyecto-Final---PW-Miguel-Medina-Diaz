package co.edu.local.xfit.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.edu.local.xfit.model.Subcategoria;

/**
 * Repositorio para la entidad {@link Subcategoria}.
 *
 * <p>Proporciona operaciones CRUD y consultas personalizadas para gestionar las
 * subcategorías de productos dentro del sistema XFit. Al extender
 * {@link JpaRepository}, permite interactuar con la base de datos sin necesidad
 * de implementar manualmente consultas SQL.</p>
 *
 * <p>La entidad {@code Subcategoria} representa subdivisiones de una categoría
 * principal, como "Camisetas", "Leggings", "Shorts", etc., y está asociada a 
 * los productos correspondientes.</p>
 *
 * <h3>Consultas personalizadas:</h3>
 * <ul>
 *   <li>{@link #findByNombre(String)}: Obtiene una subcategoría según su nombre.</li>
 * </ul>
 *
 * @author Miguel Medina Diaz
 * @version 1.0
 */
@Repository
public interface SubcategoriaRepository extends JpaRepository<Subcategoria, Long>{

	/**
     * Busca una subcategoría por su nombre.
     *
     * <p>Este método permite validar la existencia de una subcategoría o
     * recuperarla para su uso en lógica de negocio, como la creación de productos
     * o la visualización del catálogo.</p>
     *
     * @param nombre el nombre de la subcategoría (por ejemplo, "Camisetas", "Pantalones").
     * @return la subcategoría encontrada o {@code null} si no existe.
     */
	public Subcategoria findByNombre(String nombre);
}
