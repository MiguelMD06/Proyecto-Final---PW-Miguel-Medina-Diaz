package co.edu.local.xfit.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import co.edu.local.xfit.dto.UsuarioDTO;
import co.edu.local.xfit.model.Producto;
import co.edu.local.xfit.model.Usuario;
import co.edu.local.xfit.services.ProductoServicio;
import co.edu.local.xfit.services.UsuarioServicio;
import jakarta.servlet.http.HttpSession;

/**
 * Controlador encargado de gestionar las vistas públicas de la tienda,
 * incluyendo catálogo general, secciones específicas (hombres, mujeres,
 * accesorios), registro, inicio de sesión y acceso de usuarios.
 *
 * <p>Este controlador no requiere autenticación, ya que muestra contenido
 * visible para cualquier usuario que ingrese al sitio.</p>
 *
 * <p>También administra el proceso de autenticación simple basado en nombre
 * de usuario y el registro de nuevos usuarios.</p>
 *
 * @author Miguel Medina Diaz
 */
@Controller
public class PublicController {
	
	@Autowired
	private UsuarioServicio usuarioServicio;
	
	@Autowired
	private ProductoServicio productoServicio;
	
	/**
     * Muestra la página de inicio con el listado de productos más recientes.
     *
     * @param model Modelo para enviar datos a la vista.
     * @return La plantilla {@code index.html}.
     */
	@GetMapping("/")
	public String mostrarInicio(Model model) {
		model.addAttribute("productos", productoServicio.listarVistaProductos().reversed().subList(0, productoServicio.listarVistaProductos().size()));
		return "index";
	}
	
	/**
     * Muestra la página con los productos de la categoría de hombres,
     * filtrados por subcategoría: superior, inferior y calzado.
     *
     * @param model Modelo donde se envían los productos filtrados.
     * @return La plantilla {@code hombres.html}.
     */
	@GetMapping("/public/hombres")
	public String mostrarHombres(Model model) {
		List<Producto> superior = productoServicio.listarProductosHombres()
	            .stream()
	            .filter(a -> a.getSubcategoria() != null &&
	                         a.getSubcategoria().getNombre().equals("SUPERIOR"))
	            .toList();
		List<Producto> inferior = productoServicio.listarProductosHombres()
				.stream()
				.filter(a -> a.getSubcategoria() != null &&
				a.getSubcategoria().getNombre().equals("INFERIOR"))
				.toList();
		List<Producto> calzado = productoServicio.listarProductosHombres()
				.stream()
				.filter(a -> a.getSubcategoria() != null &&
				a.getSubcategoria().getNombre().equals("CALZADO"))
				.toList();
		model.addAttribute("superior", superior);
		model.addAttribute("inferior", inferior);
		model.addAttribute("calzado", calzado);
		return "hombres";
	}
	
	/**
     * Muestra los productos de la categoría mujeres,
     * filtrados por superior, inferior y calzado.
     *
     * @param model Modelo para enviar los productos a la vista.
     * @return La plantilla {@code mujeres.html}.
     */
	@GetMapping("/public/mujeres")
	public String mostrarMujeres(Model model) {
		List<Producto> superior = productoServicio.listarProductosMujeres()
	            .stream()
	            .filter(a -> a.getSubcategoria() != null &&
	                         a.getSubcategoria().getNombre().equals("SUPERIOR"))
	            .toList();
		List<Producto> inferior = productoServicio.listarProductosMujeres()
				.stream()
				.filter(a -> a.getSubcategoria() != null &&
				a.getSubcategoria().getNombre().equals("INFERIOR"))
				.toList();
		List<Producto> calzado = productoServicio.listarProductosMujeres()
				.stream()
				.filter(a -> a.getSubcategoria() != null &&
				a.getSubcategoria().getNombre().equals("CALZADO"))
				.toList();
		model.addAttribute("superior", superior);
		model.addAttribute("inferior", inferior);
		model.addAttribute("calzado", calzado);
		return "mujeres";
	}
	
	/**
     * Muestra la página que contiene todos los accesorios disponibles.
     *
     * @param model Modelo para la vista.
     * @return La plantilla {@code accesorios.html}.
     */
	@GetMapping("/public/accesorios")
	public String mostrarAccesorios(Model model) {
		
		model.addAttribute("accesorios", productoServicio.listarProductosAccesorios());
		return "accesorios";
	}
	
	/**
     * Muestra la página de inicio de sesión.
     *
     * @return La plantilla {@code login.html}.
     */
	@GetMapping("/login")
	public String mostrarLogin() {
		return "login";
	}
	
	/**
     * Procesa el acceso del usuario mediante un nombre registrado.
     * Si el usuario existe, se almacena su ID en la sesión.
     *
     * @param usuario DTO con los datos ingresados por el usuario.
     * @param session Sesión HTTP activa.
     * @return Redirección a la página principal.
     */
	@GetMapping("/acceder")
	public String acceder(UsuarioDTO usuario, HttpSession session){
		Usuario user = usuarioServicio.obtenerUsuarioNombre(usuario.getNombre());
		if (user != null) {
			session.setAttribute("idusuario", user.getId());
		}
		return "redirect:/";
	}
	
	/**
     * Inicializa el atributo de modelo "usuario" para los formularios
     * que lo requieran.
     *
     * @return Un nuevo objeto {@link UsuarioDTO}.
     */
	@ModelAttribute("usuario")
	public UsuarioDTO NuevoUsuario() {
		return new UsuarioDTO();
	}
	
	/**
     * Muestra el formulario de registro de usuario.
     *
     * @param model Modelo para la vista.
     * @return La plantilla {@code registro.html}.
     */
	@GetMapping("/registro")
	public String mostrarRegistro(Model model) {
		model.addAttribute("usuario", new UsuarioDTO());
		return "registro";
	}
	
	/**
     * Procesa el registro de un nuevo usuario.
     * <p>
     * Si el correo no está registrado, crea el nuevo usuario;
     * de lo contrario, redirige con un mensaje de error.
     * </p>
     *
     * @param usuarioDTO Datos del usuario ingresado en el formulario.
     * @return Redirección según éxito o error.
     */
	@PostMapping("/registro")
	public String registrarUsuario(@ModelAttribute("usuario") UsuarioDTO usuarioDTO) {
		if (usuarioServicio.validarEmail(usuarioDTO)) {
			usuarioServicio.crearUsuario(usuarioDTO);
			return "redirect:/registro?exito";
		}else {
			return "redirect:/registro?error";
		}
	}
}
