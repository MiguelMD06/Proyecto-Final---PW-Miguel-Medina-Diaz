package co.edu.local.xfit.dto;

import java.util.Collection;
import java.util.List;

import co.edu.local.xfit.model.Pedido;
import co.edu.local.xfit.model.Rol;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioDTO {

	private Long id;
	
	private String nombre;
	
	private String primerApellido;
	
	private String segundoApellido;
	
	private String email;
	
	private String telefono;
	
	private String contrasena;
	
	private String direccion;
	
	private Collection<Rol> rol;
	
    private List<Pedido> pedidos;
}
