package co.edu.local.xfit.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.edu.local.xfit.model.Categoria;

/**
 * Repositorio para la entidad {@link Categoria}.
 * 
 * <p>Esta interfaz extiende {@link JpaRepository}, lo que proporciona operaciones
 * CRUD y consultas básicas sin necesidad de implementación explícita.</p>
 * 
 * <p>El repositorio permite gestionar las categorías de productos dentro del sistema
 * XFit, facilitando su persistencia y recuperación desde la base de datos.</p>
 * 
 * <p>El identificador de la entidad {@code Categoria} es de tipo {@code Long}.</p>
 * 
 * @author Miguel Medina Diaz
 * @version 1.0
 */
@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long>{
	
	 /**
     * Busca una categoría por su nombre.
     * 
     * <p>Este método permite obtener una instancia de {@link Categoria} cuyo
     * atributo {@code nombre} coincida exactamente con el valor proporcionado.</p>
     *
     * @param nombre nombre de la categoría a buscar. No debe ser nulo.
     * @return la categoría correspondiente, o {@code null} si no existe.
     */
	public Categoria findByNombre(String nombre);
}
