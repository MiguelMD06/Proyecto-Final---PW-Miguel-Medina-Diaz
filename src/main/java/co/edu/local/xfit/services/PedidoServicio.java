package co.edu.local.xfit.services;

import java.util.List;

import co.edu.local.xfit.model.Pedido;
import co.edu.local.xfit.model.Usuario;

/**
 * Servicio encargado de gestionar las operaciones relacionadas con los pedidos
 * realizados por los usuarios dentro del sistema.
 * <p>
 * Esta interfaz define los métodos esenciales para crear, consultar y obtener
 * información detallada de los pedidos registrados. Las implementaciones deben
 * encargarse de manejar la persistencia, validación y recuperación de datos.
 * </p>
 *
 * <p>Incluye operaciones para:</p>
 * <ul>
 *   <li>Guardar un nuevo pedido.</li>
 *   <li>Buscar pedidos asociados a un usuario.</li>
 *   <li>Listar todos los pedidos del sistema.</li>
 *   <li>Buscar un pedido específico por su identificador.</li>
 * </ul>
 *
 * @author Miguel Medina Diaz
 * @version 1.0
 */
public interface PedidoServicio {

	/**
     * Guarda un pedido en la base de datos.
     * <p>
     * Permite registrar un pedido completo asociado a un usuario, incluyendo sus
     * detalles y metadatos correspondientes. La implementación debe encargarse
     * de validar el pedido y persistirlo.
     * </p>
     *
     * @param pedido Objeto {@link Pedido} que contiene toda la información del pedido a guardar.
     * @return El objeto {@link Pedido} persistido, incluyendo su identificador generado.
     * @throws IllegalArgumentException Si el objeto pedido es nulo o contiene datos inválidos.
     */
	public Pedido save(Pedido pedido);
	 /**
     * Busca y devuelve la lista de pedidos asociados a un usuario específico.
     *
     * @param usuario Objeto {@link Usuario} del cual se desean consultar sus pedidos.
     * @return Lista de objetos {@link Pedido} realizados por el usuario.
     *         Si no existen pedidos, retorna una lista vacía.
     */
	public List<Pedido> buscarPorUsuario(Usuario usuario);
	/**
     * Recupera todos los pedidos almacenados en el sistema.
     *
     * @return Lista completa de {@link Pedido}. Si no existen pedidos, retorna una lista vacía.
     */
	public List<Pedido> buscarTodos();
	/**
     * Busca un pedido en la base de datos mediante su ID.
     *
     * @param id Identificador único del pedido a consultar.
     * @return El objeto {@link Pedido} correspondiente al ID solicitado, o {@code null} si no existe.
     */
	public Pedido buscarPorId(Long id);
}
