package co.edu.local.xfit.model;

import jakarta.annotation.Nonnull;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Representa un rol dentro del sistema de autenticación y autorizaciones de la
 * aplicación XFit.
 * 
 * <p>
 * La entidad {@code Rol} define los permisos o niveles de acceso que pueden
 * tener los usuarios registrados. Cada rol posee un nombre único
 * (por ejemplo, {@code ROLE_ADMIN}, {@code ROLE_USER}), el cual se usa para
 * controlar el acceso a funcionalidades protegidas mediante Spring Security.
 * </p>
 *
 * <p>
 * Es una entidad simple utilizada para asignar uno o varios roles a los
 * usuarios mediante la relación en el modelo {@link Usuario}.
 * </p>
 * 
 * <p>
 * Mapeos:
 * <ul>
 *   <li>Se almacena en la tabla {@code rol}.</li>
 *   <li>El campo {@code nombre} es único para evitar duplicación de roles.</li>
 * </ul>
 * </p>
 * 
 * @author Miguel Medina Diaz
 * @version 1.0
 */
@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "rol")
public class Rol {

	/**
     * Identificador único del rol (clave primaria).
     */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	/**
     * Nombre único del rol.
     * <p>
     * Ejemplos: {@code ROLE_ADMIN}, {@code ROLE_USER}, {@code ROLE_SELLER}.
     * </p>
     */
	@Nonnull
	@Column(name="nombre", unique = true)
	private String nombre;
	
	
}
