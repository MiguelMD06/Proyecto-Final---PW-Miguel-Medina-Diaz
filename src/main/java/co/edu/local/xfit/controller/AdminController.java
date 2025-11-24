package co.edu.local.xfit.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import co.edu.local.xfit.dto.ProductoDTO;
import co.edu.local.xfit.model.Pedido;
import co.edu.local.xfit.model.Usuario;
import co.edu.local.xfit.services.ImageService;
import co.edu.local.xfit.services.PedidoServicio;
import co.edu.local.xfit.services.ProductoServicio;
import co.edu.local.xfit.services.SubcategoriaServicio;
import co.edu.local.xfit.services.UsuarioServicio;
import jakarta.servlet.http.HttpSession;


/**
 * Controlador encargado de gestionar las funcionalidades administrativas del sistema,
 * incluyendo la administración de productos, pedidos y categorías.
 * <p>
 * Este controlador procesa solicitudes bajo la ruta base <code>/admin</code> y proporciona
 * vistas y acciones relacionadas con la gestión de inventario y operaciones internas.
 * </p>
 *
 * <h2>Funciones principales</h2>
 * <ul>
 *   <li>Mostrar panel administrativo con productos registrados.</li>
 *   <li>Crear, editar y eliminar productos.</li>
 *   <li>Listar pedidos realizados por los usuarios.</li>
 * </ul>
 *
 * <p>Requiere que el usuario autenticado tenga rol de administrador.</p>
 *
 * @author Miguel Medina Diaz
 * @version 1.0
 * @since 1.0
 */
@Controller
@RequestMapping("/admin")
public class AdminController {

	@Autowired
	private ProductoServicio productoServicio;
	
	@Autowired
	private PedidoServicio pedidoServicio;
	
	@Autowired
	private UsuarioServicio usuarioServicio;
	
	@Autowired
	private SubcategoriaServicio subcategoriaServicio;
	
	@Autowired ImageService imageService;
	
	
	/**
     * Muestra la vista principal del panel de administración, incluyendo:
     * <ul>
     *   <li>Listado de productos existentes</li>
     *   <li>Formulario para crear nuevos productos</li>
     *   <li>Listado de subcategorías disponibles</li>
     * </ul>
     *
     * @param model modelo que almacena los atributos a enviar a la vista.
     * @param session sesión actual del usuario autenticado.
     * @return la vista <code>admin</code>.
     */
	@GetMapping("/productos")
	public String mostrarAdmin(Model model, HttpSession session) {
		model.addAttribute("sesion", session.getAttribute("idusuario"));
		model.addAttribute("producto", new ProductoDTO());
		model.addAttribute("subcategorias", subcategoriaServicio.listarSubcategorias());
		model.addAttribute("productos", productoServicio.listarProductos());
		return "admin";
	}
	
	
	/**
     * Crea un objeto {@link ProductoDTO} disponible como atributo de modelo
     * para los formularios de creación y edición de productos.
     *
     * @return una instancia nueva de {@link ProductoDTO}.
     */
	@ModelAttribute("producto")
	public ProductoDTO NuevoProducto() {
		return new ProductoDTO();
	}
	
	
	/**
     * Procesa la creación de un nuevo producto. Si se incluye una imagen,
     * esta se almacena en el servidor y su URL se asocia al producto.
     *
     * @param productoDTO datos del producto enviado desde el formulario.
     * @param imagen archivo de imagen cargado por el administrador.
     * @return redirección al panel administrativo con mensaje de éxito o error.
     */
	@PostMapping("/productos/crear")
	public String registrarProducto(@ModelAttribute("producto") ProductoDTO productoDTO ,@RequestParam("imagen") MultipartFile imagen){
		
		if(!imagen.isEmpty()) {
			String url = imageService.save(imagen);
			productoDTO.setImageUrl(url);
		}
		if (productoServicio.validarProducto(productoDTO)) {
			productoServicio.crearProducto(productoDTO);
			return "redirect:/admin/productos?exito";
		}else {
			return "redirect:/admin/productos?error";
		}
	}
	
	/**
     * Actualiza la información de un producto existente.
     * Si se envía una nueva imagen, se reemplaza la anterior.
     *
     * @param productoDTO objeto con los datos actualizados del producto.
     * @param imagen archivo de imagen cargado, puede ser opcional.
     * @return redirección indicando éxito o error.
     */
	@PostMapping("/productos/editar")
	public String actualizarProducto(@ModelAttribute("producto") ProductoDTO productoDTO ,@RequestParam("imagen") MultipartFile imagen){
		if(!imagen.isEmpty()) {
			String url = imageService.save(imagen);
			productoDTO.setImageUrl(url);
		}
		if (productoServicio.validarProductoActualizar(productoDTO)) {
			productoServicio.actualizarProducto(productoDTO);
			return "redirect:/admin/productos?exitoactualizar";
		}else {
			return "redirect:/admin/productos?erroractualizar";
		}
	}
	
	/**
     * Elimina un producto del inventario según su identificador.
     *
     * @param id identificador único del producto.
     * @return una redirección con mensaje de éxito o error.
     */
	@PostMapping("/productos/eliminar")
	public String eliminarProducto(@RequestParam("id") Long id){
		if (productoServicio.existProducto(id)) {
			productoServicio.eliminarProducto(id);
			return "redirect:/admin/productos?exitoeliminar";
		}else {
			return "redirect:/admin/productos?erroreliminar";
		}
	}
	
	 /**
     * Obtiene y muestra todos los pedidos registrados en el sistema.
     *
     * @param model modelo que contiene la información enviada a la vista.
     * @param session sesión activa del usuario administrador.
     * @return la vista <code>comprasAdmin</code> con los pedidos listados.
     */
	@GetMapping("/pedidos")
	public String obtenerCompras(Model model, HttpSession session) {
		model.addAttribute("sesion", session.getAttribute("idusuario"));
		List<Pedido> pedidos = pedidoServicio.buscarTodos();
		model.addAttribute("pedidos", pedidos);
		return "comprasAdmin";
	}
	
}
