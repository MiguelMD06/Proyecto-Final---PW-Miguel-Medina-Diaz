package co.edu.local.xfit.servicesimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.edu.local.xfit.model.Pedido;
import co.edu.local.xfit.model.PedidoDetalles;
import co.edu.local.xfit.model.Producto;
import co.edu.local.xfit.model.TallaStock;
import co.edu.local.xfit.model.Usuario;
import co.edu.local.xfit.repository.PedidoRepository;
import co.edu.local.xfit.repository.ProductoRepository;
import co.edu.local.xfit.repository.TallaStockRepository;
import co.edu.local.xfit.services.PedidoServicio;

/**
 * Implementación de {@link PedidoServicio} que gestiona la lógica relacionada
 * con los pedidos dentro del sistema XFit.
 *
 * Este servicio administra la creación de pedidos, la actualización del stock según
 * las tallas solicitadas y la consulta de pedidos por usuario o de forma global.
 * @author Miguel Medina Diaz
 * @version 1.0
 */
@Service
public class PedidoServicioImpl implements PedidoServicio{

	@Autowired
	private PedidoRepository pedidoRepository;
	
	@Autowired
	private ProductoRepository productoRepository;
	
	@Autowired
	private TallaStockRepository tallaStockRepository;
	
	/**
     * Guarda un pedido y actualiza el stock correspondiente de cada producto según
     * las tallas y cantidades especificadas en los detalles del pedido.
     *
     * <p>Por cada {@link PedidoDetalles}, se obtiene el producto asociado y luego
     * se busca la talla específica para restar la cantidad solicitada.</p>
     *
     * <p><b>NOTA:</b> Este método asume que todos los IDs proporcionados existen
     * en la base de datos. Utiliza {@code get()} sobre Optional, lo cual puede lanzar
     * una excepción si no se encuentran registros.</p>
     *
     * @param pedido el pedido a guardar, incluyendo sus detalles
     * @return el pedido persistido en la base de datos
     */
	@Override
	public Pedido save(Pedido pedido) {
		List<PedidoDetalles> detalles = pedido.getItems();
		for (PedidoDetalles detalle : detalles) {
			Long productoId = detalle.getProducto().getId();
			Producto producto = productoRepository.findById(productoId).get();
			List<TallaStock> tallas = producto.getTallas();
			for (TallaStock talla : tallas) {
				if (talla.getTalla().equals(tallaStockRepository.findById(detalle.getTalla()).get().getTalla()))
				talla.setStock(talla.getStock() - detalle.getCantidad());
			}
		}
		return pedidoRepository.save(pedido);
	}
	
	/**
     * Busca todos los pedidos asociados a un usuario dado.
     *
     * @param usuario el usuario cuyos pedidos se desean consultar
     * @return lista de pedidos realizados por el usuario
     */
	@Override
	public List<Pedido> buscarPorUsuario(Usuario usuario) {
		return pedidoRepository.findByUsuario(usuario);
	}
	
	/**
     * Obtiene todos los pedidos registrados en el sistema.
     *
     * @return lista de todos los pedidos
     */
	@Override
	public List<Pedido> buscarTodos() {
		return pedidoRepository.findAll();
	}
	
	/**
     * Busca un pedido por su identificador único.
     *
     * <p>Utiliza {@code get()} sobre Optional, lo cual puede lanzar una excepción
     * si el pedido no existe.</p>
     *
     * @param id identificador del pedido
     * @return el pedido encontrado
     */
	@Override
	public Pedido buscarPorId(Long id) {
		return pedidoRepository.findById(id).get();
	}
}
