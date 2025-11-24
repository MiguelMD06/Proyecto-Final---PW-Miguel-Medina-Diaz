package co.edu.local.xfit.servicesimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.edu.local.xfit.model.Subcategoria;
import co.edu.local.xfit.repository.SubcategoriaRepository;
import co.edu.local.xfit.services.SubcategoriaServicio;

/**
 * Implementación del servicio {@link SubcategoriaServicio} que gestiona la
 * consulta de subcategorías dentro del sistema XFit.
 *
 * <p>Este servicio actúa como capa intermedia entre el controlador y el repositorio,
 * proporcionando métodos para obtener información relacionada con subcategorías.</p>
 * @author Miguel Medina Diaz
 * @version 1.0
 */
@Service
public class SubcategoriaServicioImpl implements SubcategoriaServicio{

	@Autowired
	private SubcategoriaRepository subcategoriaRepository;
	
	/**
     * Obtiene la lista completa de subcategorías almacenadas en el sistema.
     *
     * @return lista de todas las subcategorías
     */
	@Override
	public List<Subcategoria> listarSubcategorias() {
		return subcategoriaRepository.findAll();
	}
}
