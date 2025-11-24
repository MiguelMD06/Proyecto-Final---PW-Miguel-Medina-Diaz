package co.edu.local.xfit.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.edu.local.xfit.model.Pedido;
import co.edu.local.xfit.model.Usuario;

/**
 * Repositorio para la entidad {@link Pedido}.
 *
 * <p>Proporciona métodos CRUD y consultas adicionales para gestionar los pedidos
 * realizados en la tienda XFit. Extiende {@link JpaRepository}, lo que permite
 * trabajar con la persistencia de datos sin necesidad de implementar código SQL
 * manualmente.</p>
 *
 * <p>La entidad {@code Pedido} almacena información relacionada con la compra de productos,
 * incluyendo el usuario asociado, el total del pedido, la fecha de creación y 
 * sus detalles.</p>
 *
 * <h3>Consultas personalizadas:</h3>
 * <ul>
 *   <li>{@link #findByUsuario(Usuario)}: Obtiene todos los pedidos realizados por un usuario específico.</li>
 * </ul>
 *
 * @author Miguel Medina Diaz
 * @version 1.0
 */
@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long>{
	
	/**
     * Obtiene la lista de pedidos asociados a un usuario específico.
     *
     * @param usuario el usuario del cual se desean consultar sus pedidos.
     * @return una lista de {@link Pedido} pertenecientes al usuario dado.
     */
	public List<Pedido> findByUsuario(Usuario usuario);
}
