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

@Entity
@Table(name = "usuarios")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Usuario {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Nonnull
	@Column(name = "user_nombre", nullable = false)
	private String nombre;
	
	@Nonnull
	@Column(name = "user_primer_apellido", nullable = false)
	private String primerApellido;
	
	@Column(name = "user_segundo_apellido")
	private String segundoApellido;
	
	@Nonnull
	@Column(name = "user_email", nullable = false, unique = true)
	private String email;
	
	@Nonnull
	@Column(name = "user_telefono", nullable = false)
	private String telefono;
	
	@Nonnull
	@Column(name = "user_contrasena", nullable = false)
	private String contrasena;
	
	@Column(name = "user_direccion")
	private String direccion;
	
	@Nonnull
	@ManyToMany(fetch = FetchType.EAGER)
	@JoinTable(	name = "usuarios_roles",
				joinColumns = @JoinColumn(name = "usuario_id",referencedColumnName = "id"),
				inverseJoinColumns = @JoinColumn(name = "rol_id", referencedColumnName = "id")
			)
	private Collection<Rol> rol;
	
    @OneToMany(mappedBy = "usuario")
    private List<Pedido> pedidos;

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
    
    
}
