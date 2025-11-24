package co.edu.local.xfit.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.edu.local.xfit.model.Rol;

/**
 * Repositorio para la entidad {@link Rol}.
 *
 * <p>Proporciona acceso a operaciones CRUD y consultas personalizadas relacionadas
 * con los roles de usuario dentro del sistema XFit. Al extender
 * {@link JpaRepository}, permite realizar consultas a la base de datos sin
 * necesidad de escribir código SQL explícito.</p>
 *
 * <p>La entidad {@code Rol} representa los diferentes tipos de permisos o perfiles
 * asignados a los usuarios del sistema, tales como "ADMIN", "CLIENTE", entre otros.
 * Este repositorio facilita la gestión y validación de roles.</p>
 *
 * <h3>Consultas personalizadas:</h3>
 * <ul>
 *   <li>{@link #findByNombre(String)}: Permite recuperar un rol específico a partir de su nombre.</li>
 * </ul>
 *
 * @author Miguel Medina Diaz
 * @version 1.0
 */
@Repository
public interface RolRepository extends JpaRepository<Rol, Long>{

	 /**
     * Busca un rol por su nombre.
     *
     * <p>Este método resulta útil para validar la existencia de roles antes de
     * asignarlos a un usuario o durante el proceso de autenticación y autorización.</p>
     *
     * @param nombre el nombre del rol a buscar (por ejemplo, "ADMIN", "CLIENTE").
     * @return el rol correspondiente, o {@code null} si no existe.
     */
	public Rol findByNombre(String nombre);
}
