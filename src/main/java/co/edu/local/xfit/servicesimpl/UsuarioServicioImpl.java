package co.edu.local.xfit.servicesimpl;

import java.util.Arrays;

import java.util.Collection;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import co.edu.local.xfit.dto.UsuarioDTO;
import co.edu.local.xfit.model.Rol;
import co.edu.local.xfit.model.Usuario;
import co.edu.local.xfit.repository.RolRepository;
import co.edu.local.xfit.repository.UsuarioRepository;
import co.edu.local.xfit.services.UsuarioServicio;
import jakarta.servlet.http.HttpSession;

/**
 * Implementación del servicio {@link UsuarioServicio}, encargada de gestionar
 * la lógica relacionada con usuarios, incluyendo validación de correo,
 * creación de cuentas, obtención de usuarios y autenticación integrada con
 * Spring Security mediante {@link UserDetails}.
 *
 * <p>Además, esta clase implementa la carga de usuarios por nombre de usuario
 * (en este caso correo electrónico) para el proceso de login, mapeando roles
 * a autoridades reconocidas por Spring Security.</p>
 * @author Miguel Medina Diaz
 * @version 1.0
 */
@Service
public class UsuarioServicioImpl implements UsuarioServicio{

	@Autowired
	private UsuarioRepository usuarioRepository;
	
	@Autowired
	private RolRepository rolrepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	HttpSession session;
	
	//Validación
	
	/**
     * Verifica si el correo electrónico del usuario ya está registrado.
     *
     * @param usuarioDTO DTO con los datos del usuario a validar
     * @return {@code true} si el correo es válido (no existe en la base), {@code false} si ya está registrado
     */
	@Override
	public boolean validarEmail(UsuarioDTO usuarioDTO) {
		Usuario usuario = usuarioRepository.findByEmail(usuarioDTO.getEmail());
		if (usuario == null) {
			return true;
		}
		
		return false;
	}
	
	/**
     * Crea un nuevo usuario a partir de un {@link UsuarioDTO}.
     *
     * <p>Reglas implementadas:
     * <ul>
     *   <li>Si no existe ningún usuario en la base de datos, el primero creado obtiene el rol de administrador.</li>
     *   <li>El resto de usuarios obtienen automáticamente el rol de usuario estándar.</li>
     *   <li>La contraseña se almacena encriptada.</li>
     * </ul>
     * </p>
     *
     * @param usuarioDTO datos del usuario a crear
     * @return el usuario persistido
     */
	@Override
	public Usuario crearUsuario(UsuarioDTO usuarioDTO) {
		if (usuarioRepository.findAll().size() == 0) {
			Usuario usuario = new Usuario(usuarioDTO.getNombre().toLowerCase(), usuarioDTO.getPrimerApellido().toLowerCase(), usuarioDTO.getSegundoApellido().toLowerCase(), usuarioDTO.getEmail().toLowerCase(), usuarioDTO.getTelefono(), passwordEncoder.encode(usuarioDTO.getContrasena()), Arrays.asList(rolrepository.findByNombre("ROLE_ADMIN")));
			return usuarioRepository.save(usuario);
		}
		Usuario usuario = new Usuario(usuarioDTO.getNombre().toLowerCase(), usuarioDTO.getPrimerApellido().toLowerCase(), usuarioDTO.getSegundoApellido().toLowerCase(), usuarioDTO.getEmail().toLowerCase(), usuarioDTO.getTelefono(), passwordEncoder.encode(usuarioDTO.getContrasena()),usuarioDTO.getDireccion(), Arrays.asList(rolrepository.findByNombre("ROLE_USER")));
		return usuarioRepository.save(usuario);
	}
	
	/**
     * Obtiene un usuario por su identificador.
     *
     * @param id ID del usuario
     * @return el usuario encontrado
     * @throws java.util.NoSuchElementException si el usuario no existe
     */
	@Override
	public Usuario obtenerUsuario(Long id) {
		return usuarioRepository.findById(id).get();
	}
	
	/**
     * Obtiene un usuario según su nombre.
     *
     * @param nombre nombre del usuario
     * @return el usuario con dicho nombre, o {@code null} si no existe
     */
	@Override
	public Usuario obtenerUsuarioNombre(String nombre) {
		return usuarioRepository.findByNombre(nombre);
	}
	
	//Metodos de la la clase UserDetails Service
	
	/**
     * Carga un usuario usando su correo electrónico, utilizado por Spring Security durante el proceso de autenticación.
     *
     * <p>Si el usuario existe:
     * <ul>
     *   <li>Se almacenará el ID del usuario en la sesión HTTP.</li>
     *   <li>Se construirá un objeto {@link UserDetails} con su nombre, contraseña encriptada y roles.</li>
     * </ul>
     * </p>
     *
     * @param username correo electrónico del usuario
     * @return los detalles del usuario para autenticación
     * @throws UsernameNotFoundException si no se encuentra el usuario
     */
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Usuario usuario = usuarioRepository.findByEmail(username);
		if (usuario == null) {
			throw new UsernameNotFoundException("Usuario o Password Inválidos");
		}
		session.setAttribute("idusuario", usuario.getId());
		//User.builder().username(usuario.getNombre()).password(usuario.getContrasena()).authorities(mapearAutoridadRoles(usuario.getRol())).build();
		return new User(usuario.getNombre(),usuario.getContrasena(), mapearAutoridadRoles(usuario.getRol()));
	}
	
	/**
     * Convierte una colección de roles de base de datos a una colección
     * de objetos {@link GrantedAuthority} utilizados por Spring Security.
     *
     * @param roles colección de roles del usuario
     * @return colección de autoridades procesadas
     */
	private Collection<? extends GrantedAuthority> mapearAutoridadRoles(Collection<Rol> roles){
		return roles.stream().map(role -> new SimpleGrantedAuthority(role.getNombre())).collect(Collectors.toList());
	}
}
