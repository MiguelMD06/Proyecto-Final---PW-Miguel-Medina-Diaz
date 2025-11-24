package co.edu.local.xfit.servicesimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.edu.local.xfit.model.TallaStock;
import co.edu.local.xfit.repository.TallaStockRepository;
import co.edu.local.xfit.services.TallaServicio;

/**
 * Implementación del servicio {@link TallaServicio} encargada de gestionar
 * la obtención de información sobre tallas de productos dentro del sistema XFit.
 *
 * <p>Este servicio actúa como intermediario entre la capa de acceso a datos
 * y el resto del sistema, permitiendo la recuperación de tallas específicas
 * mediante su identificador.</p>
 * @author Miguel Medina Diaz
 * @version 1.0
 */
@Service
public class TallaServicioImpl implements TallaServicio{

	@Autowired
	private TallaStockRepository tallaRepository;
	
	/**
     * Obtiene una talla específica mediante su ID.
     *
     * <p>Este método utiliza {@code get()} sobre el Optional retornado por el repositorio,
     * lo cual puede generar una excepción {@link java.util.NoSuchElementException}
     * si la talla no existe.</p>
     *
     * @param id identificador de la talla
     * @return la talla correspondiente al ID solicitado
     * @throws java.util.NoSuchElementException si no se encuentra una talla con el ID dado
     */
	@Override
	public TallaStock obtenerTalla(Long id) {
		return tallaRepository.findById(id).get();
	}
}
