package co.edu.local.xfit.servicesimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import co.edu.local.xfit.model.PedidoDetalles;
import co.edu.local.xfit.repository.PedidoDetalleRepository;
import co.edu.local.xfit.services.PedidoDetalleServicio;

/**
 * Implementación del servicio {@link PedidoDetalleServicio} responsable de
 * gestionar las operaciones relacionadas con los detalles de los pedidos
 * dentro del sistema XFit.
 *
 * <p>Esta clase actúa como un puente entre la capa de controladores y la capa
 * de persistencia, delegando las tareas de acceso a datos al
 * {@link PedidoDetalleRepository}. Utiliza la anotación {@link Service} para
 * indicar que forma parte de la capa de servicios dentro del contexto de
 * Spring.</p>
 * 
 * <p>Las operaciones implementadas permiten registrar nuevos detalles de
 * pedido en la base de datos.</p>
 * 
 * @author Miguel Medina Diaz
 * @version 1.0
 */
@Service
public class PedidoDetallesServicioImpl implements PedidoDetalleServicio{

	/**
     * Repositorio encargado de realizar las operaciones CRUD sobre los
     * detalles de los pedidos.
     */
	@Autowired
	private PedidoDetalleRepository pedidoDetalleRepository;
	
	/**
     * Guarda un detalle de pedido en la base de datos.
     *
     * <p>Este método utiliza el repositorio para persistir un objeto de tipo
     * {@link PedidoDetalles}, ya sea creando un nuevo registro o actualizando
     * uno existente.</p>
     *
     * @param detallePedido el detalle del pedido que se desea almacenar.
     * @return el objeto {@link PedidoDetalles} guardado, incluyendo cualquier 
     *         información generada automáticamente como identificadores.
     */
	@Override
	public PedidoDetalles save(PedidoDetalles detallePedido) {
		return pedidoDetalleRepository.save(detallePedido);
	}
}
