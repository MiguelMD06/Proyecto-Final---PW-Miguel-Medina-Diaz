package co.edu.local.xfit.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.edu.local.xfit.model.Usuario;

/**
 * Repositorio para la gestión de la entidad {@link Usuario}.
 *
 * <p>Este repositorio proporciona acceso a las operaciones CRUD para los
 * usuarios registrados en el sistema XFit, incluyendo su creación, búsqueda,
 * actualización y eliminación. Cada objeto {@code Usuario} representa un cliente
 * o administrador dentro de la plataforma.</p>
 *
 * <p>Al extender {@link JpaRepository}, el repositorio ofrece métodos estándar
 * para manipular los datos. Además, define consultas personalizadas para buscar
 * usuarios por su nombre o por su correo electrónico:</p>
 *
 * <ul>
 *   <li>{@link #findByNombre(String)} — Devuelve un usuario según su nombre.</li>
 *   <li>{@link #findByEmail(String)} — Devuelve un usuario según su email, 
 *       siendo este un valor único dentro del sistema.</li>
 * </ul>
 *
 * <p>Estas consultas permiten validar autenticación, mostrar información
 * personalizada y asegurar la integridad del registro de usuarios.</p>
 *
 * @version 1.0
 * @author Miguel Medina Diaz
 */
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long>{
	
	/**
     * Busca un usuario por su nombre.
     *
     * @param nombre Nombre del usuario a buscar.
     * @return El usuario correspondiente al nombre, o {@code null} si no existe.
     */
	public Usuario findByNombre(String nombre);
	
	/**
     * Busca un usuario por su correo electrónico.
     *
     * <p>Este campo es único dentro del sistema, por lo que el método debe
     * devolver como máximo un único resultado.</p>
     *
     * @param email Correo electrónico del usuario a buscar.
     * @return El usuario correspondiente al email, o {@code null} si no existe.
     */
	public Usuario findByEmail(String email);

}
