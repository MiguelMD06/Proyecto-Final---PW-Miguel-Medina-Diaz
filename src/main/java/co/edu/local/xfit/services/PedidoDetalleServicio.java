package co.edu.local.xfit.services;

import co.edu.local.xfit.model.PedidoDetalles;

/**
 * Servicio que gestiona las operaciones relacionadas con los detalles de un pedido.
 * <p>
 * Esta interfaz define los métodos necesarios para crear y almacenar los registros que
 * representan los productos asociados a un pedido específico dentro del sistema.
 * </p>
 *
 * <p>
 * Los detalles del pedido usualmente incluyen información como la cantidad solicitada,
 * el producto asociado y el subtotal correspondiente. Las implementaciones de este servicio
 * se encargan de persistir esta información en la base de datos.
 * </p>
 *
 * @author Miguel Medina Diaz
 * @version 1.0
 */
public interface PedidoDetalleServicio {
	
	/**
     * Guarda un detalle de pedido en la base de datos.
     * <p>
     * Este método permite almacenar un registro que representa un producto incluido en un pedido.
     * La implementación debe encargarse de validar y persistir el objeto recibido.
     * </p>
     *
     * @param detallePedido Objeto de tipo {@link PedidoDetalles} que contiene la información
     *                      del detalle del pedido a registrar.
     * @return El objeto {@link PedidoDetalles} ya persistido, incluyendo su identificador generado.
     * @throws IllegalArgumentException Si el objeto recibido es nulo o contiene información inválida.
     */
	public PedidoDetalles save(PedidoDetalles detallePedido);

}
