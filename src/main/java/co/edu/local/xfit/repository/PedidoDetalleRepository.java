package co.edu.local.xfit.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.edu.local.xfit.model.PedidoDetalles;

/**
 * Repositorio para la entidad {@link PedidoDetalles}.
 *
 * <p>Esta interfaz extiende {@link JpaRepository}, permitiendo realizar operaciones
 * CRUD y consultas básicas sobre los detalles de un pedido dentro del sistema XFit.</p>
 *
 * <p>Los detalles de pedido representan los productos asociados a un pedido,
 * incluyendo información como precio unitario, cantidad, talla y subtotal.</p>
 *
 * <p>El identificador de {@code PedidoDetalles} es de tipo {@code Long}.</p>
 *
 * @author Miguel Medina Diaz
 * @version 1.0
 */
@Repository
public interface PedidoDetalleRepository extends JpaRepository<PedidoDetalles, Long>{

}
