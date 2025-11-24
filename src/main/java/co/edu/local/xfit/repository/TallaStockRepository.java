package co.edu.local.xfit.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.edu.local.xfit.model.TallaStock;

/**
 * Repositorio para la entidad {@link TallaStock}.
 *
 * <p>Este repositorio permite realizar operaciones CRUD sobre los registros de
 * tallas y existencias de productos dentro del sistema XFit. Cada instancia de
 * {@code TallaStock} representa una talla específica (por ejemplo, S, M, L)
 * asociada a un producto y su cantidad disponible en inventario.</p>
 *
 * <p>Al extender {@link JpaRepository}, este repositorio proporciona acceso
 * inmediato a métodos como:</p>
 * <ul>
 *   <li>Guardar nuevas tallas o actualizarlas.</li>
 *   <li>Buscar por ID.</li>
 *   <li>Eliminar tallas asociadas a un producto.</li>
 *   <li>Listar todas las combinaciones de talla–stock.</li>
 * </ul>
 *
 * <p>Se puede ampliar agregando métodos personalizados según necesidades del
 * inventario, como búsqueda por producto o por nombre de talla.</p>
 *
 * @author Miguel Medina Diaz
 * @version 1.0
 */
@Repository
public interface TallaStockRepository extends JpaRepository<TallaStock, Long>{

	
}
