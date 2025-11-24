package co.edu.local.xfit.services;

import co.edu.local.xfit.model.TallaStock;

/**
 * Servicio encargado de gestionar las operaciones relacionadas con las tallas 
 * y su stock dentro del sistema XFit.
 * <p>
 * Esta interfaz define métodos para la consulta de información correspondiente 
 * a la disponibilidad de tallas asociadas a un producto.
 * </p>
 *
 * <p>Las funcionalidades incluyen:</p>
 * <ul>
 *   <li>Obtener una talla específica junto con su stock disponible.</li>
 * </ul>
 *
 * @author Miguel Medina Diaz
 * @version 1.0
 */
public interface TallaServicio {

	/**
     * Obtiene una talla específica y su stock asociado mediante su identificador.
     *
     * @param id Identificador único de la talla a consultar.
     * @return El objeto {@link TallaStock} correspondiente a la talla buscada.  
     *         Si no existe una talla con el ID proporcionado, puede retornar {@code null}.
     */
	public TallaStock obtenerTalla(Long id);
}
