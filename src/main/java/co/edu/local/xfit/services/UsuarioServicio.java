package co.edu.local.xfit.services;

import org.springframework.security.core.userdetails.UserDetailsService;

import co.edu.local.xfit.dto.UsuarioDTO;
import co.edu.local.xfit.model.Usuario;

/**
 * Servicio encargado de gestionar las operaciones relacionadas con los usuarios 
 * dentro del sistema XFit.
 * <p>
 * Esta interfaz extiende {@link UserDetailsService} para integrar la gestión 
 * de usuarios con el sistema de autenticación de Spring Security.  
 * Proporciona métodos para la creación, consulta y validación de usuarios.
 * </p>
 *
 * <p>Las funcionalidades incluyen:</p>
 * <ul>
 *   <li>Registrar nuevos usuarios.</li>
 *   <li>Obtener usuarios por su ID o nombre.</li>
 *   <li>Validación de datos como el correo electrónico.</li>
 * </ul>
 *
 * @author Miguel Medina Diaz
 * @version 1.0
 */
public interface UsuarioServicio extends UserDetailsService{

	 /**
     * Crea un nuevo usuario en el sistema a partir de la información proporcionada
     * en un objeto {@link UsuarioDTO}.
     *
     * @param usuarioDTO Datos del usuario a registrar, incluyendo nombre, apellidos,
     *                   correo electrónico, teléfono, contraseña y roles.
     * @return El objeto {@link Usuario} creado y persistido en la base de datos.
     */
	public Usuario crearUsuario(UsuarioDTO usuarioDTO);
	/**
     * Obtiene un usuario mediante su identificador único.
     *
     * @param id Identificador del usuario buscado.
     * @return El objeto {@link Usuario} correspondiente al ID proporcionado, o 
     *         {@code null} si no existe.
     */
	public Usuario obtenerUsuario(Long id);
	/**
     * Obtiene un usuario mediante su nombre.
     *
     * @param nombre Nombre del usuario a buscar.
     * @return El objeto {@link Usuario} correspondiente al nombre indicado,
     *         o {@code null} si no existe.
     */
	public Usuario obtenerUsuarioNombre(String nombre);
	/**
     * Valida que el correo electrónico proporcionado en el DTO no esté ya registrado
     * en el sistema.
     *
     * @param usuarioDTO Contiene el correo electrónico a verificar.
     * @return {@code true} si el correo es válido y no está registrado; 
     *         {@code false} si ya existe en la base de datos.
     */
	public boolean validarEmail(UsuarioDTO usuarioDTO);
}
