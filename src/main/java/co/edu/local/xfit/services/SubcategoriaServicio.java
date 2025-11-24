package co.edu.local.xfit.services;

import java.util.List;

import co.edu.local.xfit.model.Subcategoria;

/**
 * Servicio encargado de administrar las operaciones relacionadas con las 
 * subcategorías dentro del sistema XFit.
 * <p>
 * Esta interfaz define los métodos necesarios para consultar las subcategorías 
 * disponibles, las cuales están asociadas a categorías principales y permiten 
 * organizar los productos del catálogo.
 * </p>
 *
 * <p>Las funcionalidades incluyen:</p>
 * <ul>
 *   <li>Listar todas las subcategorías registradas.</li>
 * </ul>
 *
 * @author Miguel Medina Diaz
 * @version 1.0
 */
public interface SubcategoriaServicio {

	/**
     * Recupera la lista completa de subcategorías registradas en el sistema.
     * <p>
     * Puede ser utilizada para carga de catálogos, formularios de creación 
     * de productos o filtros de navegación.
     * </p>
     *
     * @return Una lista de objetos {@link Subcategoria}.  
     *         Si no existen subcategorías, devuelve una lista vacía.
     */
	public List<Subcategoria> listarSubcategorias();
}
