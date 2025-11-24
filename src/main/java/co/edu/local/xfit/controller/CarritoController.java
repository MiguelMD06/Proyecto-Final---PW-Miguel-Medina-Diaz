package co.edu.local.xfit.controller;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import co.edu.local.xfit.model.Pedido;
import co.edu.local.xfit.model.PedidoDetalles;
import co.edu.local.xfit.model.Producto;
import co.edu.local.xfit.model.TallaStock;
import co.edu.local.xfit.model.Usuario;
import co.edu.local.xfit.services.PedidoDetalleServicio;
import co.edu.local.xfit.services.PedidoServicio;
import co.edu.local.xfit.services.ProductoServicio;
import co.edu.local.xfit.services.TallaServicio;
import co.edu.local.xfit.services.UsuarioServicio;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;


/**
 * Controlador encargado de gestionar todas las operaciones relacionadas con el carrito de compras,
 * creación de pedidos, visualización de compras previas y detalles de pedidos.
 * 
 * Este controlador mantiene una lista temporal de {@link PedidoDetalles} que funciona como
 * carrito para el usuario actual, así como un objeto {@link Pedido} sobre el cual se va calculando
 * el total y finalmente se persiste en la base de datos.
 * 
 * @author Miguel Medina Diaz
 */
@Controller
public class CarritoController {
	
	@Autowired
	private ProductoServicio productoServicio;
	
	@Autowired
	private PedidoServicio pedidoServicio;
	
	@Autowired
	private PedidoDetalleServicio pedidoDetalleServicio;
	
	@Autowired
	private UsuarioServicio usuarioServicio;
	
	@Autowired
	private TallaServicio tallaServicio;
	
	/** Lista que almacena los detalles de productos añadidos al carrito. */
	List<PedidoDetalles> detalles = new ArrayList<PedidoDetalles>();
	
	/** Objeto pedido sobre el cual se calcula el total y se guarda al finalizar la compra. */
	Pedido pedido = new Pedido();
	
	 /**
     * Muestra la vista del carrito de compras.
     *
     * @param model Modelo para enviar los datos a la vista.
     * @return Nombre de la vista "carrito".
     */
	@GetMapping("/usuario/carrito")
	public String mostrarCarrito(Model model) {
		if (pedido.getTotal() == null)
			pedido.setTotal(BigDecimal.ZERO);
		model.addAttribute("carrito", detalles);
		model.addAttribute("orden", pedido);
		return "carrito";
	}
	
	/**
     * Añade un producto al carrito de compras.
     * 
     * @param productoId ID del producto que se desea añadir.
     * @param tallaId ID de la talla seleccionada.
     * @param cantidad Cantidad del producto seleccionado.
     * @param modelo Modelo para enviar datos a la vista.
     * @param request Objeto HTTP para obtener información adicional (como el referer).
     * @return Redirección al carrito actual.
     */
	@PostMapping("/usuario/carrito/add")
	public String añadirCart(@RequestParam Long productoId,@RequestParam Long tallaId, @RequestParam int cantidad,
			Model modelo, HttpServletRequest request) {
		String referer = request.getHeader("referer");
		PedidoDetalles detallePedido = new PedidoDetalles();
		Producto producto = new Producto();
		TallaStock talla = new TallaStock();
		BigDecimal sumaTotal  = BigDecimal.ZERO;
		
		Producto productoOpt = productoServicio.obtenerProducto(productoId);
		TallaStock tallaOpt = tallaServicio.obtenerTalla(tallaId);
		talla = tallaOpt;
		producto = productoOpt;
		
		detallePedido.setCantidad(cantidad);
		detallePedido.setPrecioUnitario(producto.getPrice());
		detallePedido.setSubtotal(producto.getPrice().multiply(BigDecimal.valueOf(cantidad)));
		detallePedido.setProducto(producto);
		detallePedido.setTalla(talla.getId());
		
		//Validar que el producto no se agregue 2 veces
		Long idProducto = producto.getId();
		String nombreTalla = talla.getTalla();
		boolean ingresado = detalles.stream().anyMatch(p -> (p.getProducto().getId() == idProducto) && (tallaServicio.obtenerTalla(p.getTalla()).getTalla().equals(nombreTalla)));
		
		if (!ingresado) {
			detalles.add(detallePedido);			
		}
		sumaTotal = detalles.stream().map(PedidoDetalles::getSubtotal).reduce(BigDecimal.ZERO,BigDecimal::add);
		
		pedido.setTotal(sumaTotal);
		modelo.addAttribute("carrito", detalles);
		modelo.addAttribute("orden", pedido);
		return "redirect:/usuario/carrito";
	}
	
	
	/**
     * Elimina un producto del carrito a partir de su ID.
     *
     * @param id ID del producto a eliminar del carrito.
     * @param modelo Modelo para enviar datos a la vista.
     * @return Redirección al carrito actualizado.
     */
	@GetMapping("/usuario/carrito/borrar/cart/{id}")
	public String borrarProductoCarrito(@PathVariable Long id, Model modelo) {
		List<PedidoDetalles> pedidosNuevos = new ArrayList<PedidoDetalles>();
		for (PedidoDetalles pedidoDetalle : detalles) {
			if (pedidoDetalle.getProducto().getId() != id) {
				pedidosNuevos.add(pedidoDetalle);
			}
		}
		detalles = pedidosNuevos;
		
		BigDecimal sumaTotal = BigDecimal.ZERO;		
		sumaTotal = detalles.stream().map(PedidoDetalles::getSubtotal).reduce(BigDecimal.ZERO,BigDecimal::add);
		
		pedido.setTotal(sumaTotal);
		modelo.addAttribute("carrito", detalles);
		modelo.addAttribute("orden", pedido);
		return "redirect:/usuario/carrito";
	}
	
	/**
     * Muestra un resumen del pedido antes de confirmar la compra.
     *
     * @param modelo Modelo para enviar datos a la vista.
     * @param session Sesión donde se obtiene el ID del usuario autenticado.
     * @return Vista "resumenpedido".
     */
	@GetMapping("/usuario/pedido")
	public String mostrarPedido(Model modelo, HttpSession session) {
		Usuario usuario = usuarioServicio.obtenerUsuario(Long.parseLong(session.getAttribute("idusuario").toString()));
		if (pedido.getTotal() == null)
			pedido.setTotal(BigDecimal.ZERO);
		modelo.addAttribute("usuario",usuario);
		modelo.addAttribute("carrito", detalles);
		modelo.addAttribute("orden", pedido);
		return "resumenpedido";
	}
	
	/**
     * Guarda el pedido en la base de datos y limpia el carrito.
     *
     * @param session Sesión del usuario para obtener su ID.
     * @return Redirección al inicio con mensaje de éxito o error.
     */
	@GetMapping("/usuario/pedido/guardar")
	public String guardarOrden(HttpSession session) {
		if(detalles.size()>0) {
		Usuario usuario = usuarioServicio.obtenerUsuario(Long.parseLong(session.getAttribute("idusuario").toString()));
		LocalDateTime fechaCreacion = LocalDateTime.now();
		pedido.setFechaCreacion(fechaCreacion);
		pedido.setUsuario(usuario);
		pedido.setItems(detalles);
		for (PedidoDetalles dt : detalles) {
			dt.setPedido(pedido);
		}
		pedidoServicio.save(pedido);
		//Limpiar Lista detalles y Pedido
		pedido = new Pedido();
		detalles.clear();
		return "redirect:/?Pedidoexitoso";
		}else
			return"redirect:/?PedidoInvalido";
	}
	
	 /**
     * Muestra la lista de compras realizadas por el usuario.
     *
     * @param model Modelo para enviar datos a la vista.
     * @param session Sesión del usuario autenticado.
     * @return Vista "compras".
     */
	@GetMapping("/usuario/compras")
	public String obtenerCompras(Model model, HttpSession session) {
		model.addAttribute("sesion", session.getAttribute("idusuario"));
		Usuario usuario = usuarioServicio.obtenerUsuario(Long.parseLong(session.getAttribute("idusuario").toString()));
		List<Pedido> pedidos = pedidoServicio.buscarPorUsuario(usuario);
		model.addAttribute("pedidos", pedidos);
		return "compras";
	}
	
	/**
     * Muestra los detalles de un pedido específico.
     *
     * @param id ID del pedido.
     * @param session Sesión del usuario autenticado.
     * @param model Modelo para enviar datos a la vista.
     * @return Vista "detalles".
     */
	@GetMapping("/usuario/detalles/{id}")
	public String mostrarDetalles(@PathVariable Long id, HttpSession session, Model model) {
		Pedido pedido = pedidoServicio.buscarPorId(id);
		model.addAttribute("detalles", pedido.getItems());
		model.addAttribute("sesion", session.getAttribute("idusuario"));
		return "detalles";
	}
}
