package co.edu.local.xfit.dto;

import java.util.Collection;
import java.util.List;

import co.edu.local.xfit.model.Pedido;
import co.edu.local.xfit.model.Rol;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data Transfer Object (DTO) que representa la información esencial de un usuario
 * dentro del sistema, incluyendo datos personales, credenciales de acceso,
 * roles asociados y pedidos realizados.
 *
 * <p>Este DTO es utilizado para transferir información entre capas de la aplicación
 * evitando exponer directamente la entidad Usuario.</p>
 *
 * <p>Anotaciones Lombok utilizadas:</p>
 * <ul>
 *     <li>{@code @Data}: Genera getters, setters, equals, hashCode y toString automáticamente.</li>
 *     <li>{@code @AllArgsConstructor}: Genera un constructor con todos los atributos.</li>
 *     <li>{@code @NoArgsConstructor}: Genera un constructor vacío.</li>
 * </ul>
 *
 * <p>Es común que esta clase sea utilizada durante el registro de usuarios,
 * actualización de perfil y procesos administrativos.</p>
 *
 * @author Miguel Medina Diaz
 * @version 1.0
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioDTO {

	/**
     * Identificador único del usuario.
     */
	private Long id;
	
	/**
     * Nombre del usuario.
     */
	private String nombre;
	
	/**
     * Primer apellido del usuario.
     */
	private String primerApellido;
	
	/**
     * Segundo apellido del usuario.
     */
	private String segundoApellido;
	
	/**
     * Correo electrónico del usuario utilizado para autenticación
     * y comunicación.
     */
	private String email;
	
	/**
     * Número telefónico de contacto del usuario.
     */
	private String telefono;
	
	/**
     * Contraseña del usuario en formato de texto plano dentro del DTO.
     * <p>Debe ser encriptada antes de persistirse en la base de datos.</p>
     */
	private String contrasena;
	
	/**
     * Dirección física del usuario para envíos o facturación.
     */
	private String direccion;
	
	/**
     * Colección de roles asociados al usuario.
     * <p>Define los permisos que el usuario posee dentro del sistema.</p>
     */
	private Collection<Rol> rol;
	
	/**
     * Lista de pedidos realizados por el usuario.
     * <p>Representa el historial de compras del usuario.</p>
     */
    private List<Pedido> pedidos;
}
