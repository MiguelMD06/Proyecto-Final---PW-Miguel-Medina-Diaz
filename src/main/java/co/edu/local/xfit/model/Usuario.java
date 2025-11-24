package co.edu.local.xfit.model;

import java.util.Collection;
import java.util.List;

import jakarta.annotation.Nonnull;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Representa un usuario dentro del sistema XFit.
 * 
 * <p>La entidad {@code Usuario} contiene la información personal, credenciales
 * básicas, datos de contacto y las relaciones con roles y pedidos realizados.
 * Es utilizada tanto para procesos de autenticación como para la gestión
 * administrativa de los usuarios dentro de la plataforma.</p>
 * 
 * <p>La tabla correspondiente en la base de datos es {@code usuarios}.</p>
 * 
 * @author Miguel Medina Diaz
 * @version 1.0
 */
@Entity
@Table(name = "usuarios")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Usuario {

	/**
     * Identificador único del usuario.
     * Se genera automáticamente mediante estrategia IDENTITY.
     */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	/** Nombre del usuario. No puede ser nulo. */
	@Nonnull
	@Column(name = "user_nombre", nullable = false)
	private String nombre;
	
	/** Primer apellido del usuario. No puede ser nulo. */
	@Nonnull
	@Column(name = "user_primer_apellido", nullable = false)
	private String primerApellido;
	
	/** Segundo apellido del usuario. Campo opcional. */
	@Column(name = "user_segundo_apellido")
	private String segundoApellido;
	
	/** 
     * Correo electrónico del usuario.
     * Debe ser único y no nulo.
     */
	@Nonnull
	@Column(name = "user_email", nullable = false, unique = true)
	private String email;
	
	/**
     * Número de teléfono del usuario usada para contacto.
     * No puede ser nulo.
     */
	@Nonnull
	@Column(name = "user_telefono", nullable = false)
	private String telefono;
	
	/**
     * Contraseña encriptada del usuario.
     * No puede ser nula.
     */
	@Nonnull
	@Column(name = "user_contrasena", nullable = false)
	private String contrasena;
	
	/** Dirección de residencia del usuario. Valor opcional. */
	@Column(name = "user_direccion")
	private String direccion;
	
	/**
     * Lista de roles asignados al usuario.
     * 
     * <p>La relación es de tipo Many-to-Many con carga EAGER,
     * lo que significa que los roles se cargan automáticamente
     * cuando se obtiene un usuario.</p>
     */
	@Nonnull
	@ManyToMany(fetch = FetchType.EAGER)
	@JoinTable(	name = "usuarios_roles",
				joinColumns = @JoinColumn(name = "usuario_id",referencedColumnName = "id"),
				inverseJoinColumns = @JoinColumn(name = "rol_id", referencedColumnName = "id")
			)
	private Collection<Rol> rol;
	
	/**
     * Lista de pedidos asociados a este usuario.
     * Un usuario puede tener múltiples pedidos.
     */
    @OneToMany(mappedBy = "usuario")
    private List<Pedido> pedidos;

    /**
     * Constructor para crear un usuario sin dirección, pero con roles definidos.
     *
     * @param nombre nombre del usuario
     * @param primerApellido primer apellido
     * @param segundoApellido segundo apellido (opcional)
     * @param email correo electrónico único
     * @param telefono número de teléfono
     * @param contrasena contraseña del usuario
     * @param rol lista de roles asignados
     */
	public Usuario(String nombre, String primerApellido, String segundoApellido, String email, String telefono,
			String contrasena, Collection<Rol> rol) {
		super();
		this.nombre = nombre;
		this.primerApellido = primerApellido;
		this.segundoApellido = segundoApellido;
		this.email = email;
		this.telefono = telefono;
		this.contrasena = contrasena;
		this.rol = rol;
	}

	 /**
     * Constructor que permite asignar dirección y roles.
     *
     * @param nombre nombre del usuario
     * @param primerApellido primer apellido
     * @param segundoApellido segundo apellido
     * @param email correo electrónico único
     * @param telefono número telefónico
     * @param contrasena contraseña
     * @param direccion dirección del usuario
     * @param rol lista de roles asignados
     */
	public Usuario(String nombre, String primerApellido, String segundoApellido, String email, String telefono,
			String contrasena, String direccion, Collection<Rol> rol) {
		super();
		this.nombre = nombre;
		this.primerApellido = primerApellido;
		this.segundoApellido = segundoApellido;
		this.email = email;
		this.telefono = telefono;
		this.contrasena = contrasena;
		this.direccion = direccion;
		this.rol = rol;
	}
    
	
    
}
