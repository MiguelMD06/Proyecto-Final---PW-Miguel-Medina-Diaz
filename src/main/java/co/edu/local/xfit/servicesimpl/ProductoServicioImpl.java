package co.edu.local.xfit.servicesimpl;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.edu.local.xfit.dto.ProductoDTO;
import co.edu.local.xfit.model.Producto;
import co.edu.local.xfit.model.Subcategoria;
import co.edu.local.xfit.model.TallaStock;
import co.edu.local.xfit.repository.ProductoRepository;
import co.edu.local.xfit.repository.SubcategoriaRepository;
import co.edu.local.xfit.services.ProductoServicio;
import jakarta.transaction.Transactional;

/**
 * Implementación del servicio {@link ProductoServicio} encargado de gestionar
 * la lógica relacionada con productos, incluyendo creación, actualización,
 * eliminación, listado y validación dentro del sistema XFit.
 *
 * <p>Las operaciones de creación y actualización son transaccionales debido
 * a que modifican entidades relacionadas y requieren consistencia en la persistencia.</p>
 * @author Miguel Medina Diaz
 * @version 1.0
 */
@Service
public class ProductoServicioImpl implements ProductoServicio{

	@Autowired
	private ProductoRepository productoRepository;
	
	@Autowired
	private SubcategoriaRepository subcategoriaRepository;
	
	/**
     * Obtiene un producto por su identificador.
     *
     * @param id el ID del producto
     * @return el producto encontrado
     * @throws java.util.NoSuchElementException si el producto no existe
     */
	@Override
	public Producto obtenerProducto(Long id) {
		return productoRepository.findById(id).orElseThrow();
	}
	
	/**
     * Crea un nuevo producto a partir de un {@link ProductoDTO},
     * asignándole su subcategoría y generando sus tallas con stock.
     *
     * <p>El método es transaccional para garantizar que tanto el producto como
     * sus tallas se persistan correctamente.</p>
     *
     * @param productoDTO información del producto a crear
     * @return el producto creado y persistido
     */
	@Override @Transactional
	public Producto crearProducto(ProductoDTO productoDTO) {

		Subcategoria subcategoria = subcategoriaRepository.findById(productoDTO.getSubcategoria()).orElseThrow();

		Producto producto = new Producto();
		producto.setNombre(productoDTO.getNombre());
		producto.setDescripcion(productoDTO.getDescripcion());
		producto.setPrice(productoDTO.getPrecio());
		producto.setSubcategoria(subcategoria);
		producto.setImageUrl(productoDTO.getImageUrl());

		List<TallaStock> tallas = productoDTO.getTallas().stream().map(t -> new TallaStock(t.getTalla(),t.getStock(),producto)).collect(Collectors.toCollection(ArrayList::new));

		producto.setTallas(tallas);

		return productoRepository.save(producto);
	}
	
	/**
     * Actualiza un producto existente utilizando los datos de un {@link ProductoDTO}.
     *
     * <p>Se reemplazan todas las tallas asociadas al producto, eliminando las anteriores
     * y agregando las nuevas. Si se proporciona una nueva URL de imagen, también se actualiza.</p>
     *
     * @param productoDTO DTO con los nuevos datos del producto
     * @return el producto actualizado
     * @throws java.util.NoSuchElementException si el producto o la subcategoría no existen
     */
	@Override @Transactional
	public Producto actualizarProducto(ProductoDTO productoDTO) {
		
		Subcategoria subcategoria = subcategoriaRepository.findById(productoDTO.getSubcategoria()).orElseThrow();
		
		Producto producto = productoRepository.findById(productoDTO.getId()).orElseThrow();
		producto.setNombre(productoDTO.getNombre());
		producto.setDescripcion(productoDTO.getDescripcion());
		producto.setPrice(productoDTO.getPrecio());
		producto.setSubcategoria(subcategoria);
		if (!(productoDTO.getImageUrl() == null)) {
			producto.setImageUrl(productoDTO.getImageUrl());			
		}
		
		List<TallaStock> tallas = productoDTO.getTallas().stream().map(t -> new TallaStock(t.getTalla(),t.getStock(),producto)).collect(Collectors.toCollection(ArrayList::new));
		producto.getTallas().clear();
		producto.getTallas().addAll(tallas);
		
		return productoRepository.save(producto);
	}
	
	 /**
     * Elimina un producto por su identificador.
     *
     * @param id ID del producto a eliminar
     */
	@Override
	public void eliminarProducto(Long id) {
		
		productoRepository.deleteById(id);
		
	}
	
	 /**
     * Lista todos los productos existentes.
     *
     * @return lista de productos
     */
	@Override
	public List<Producto> listarProductos() {
		return productoRepository.findAll();
	}
	
	/**
     * Lista únicamente productos que tengan al menos una talla con stock mayor a cero.
     *
     * @return lista filtrada de productos disponibles para la vista
     */
	@Override
	public List<Producto> listarVistaProductos() {
		return productoRepository.findAll().stream().filter(a -> a.getTallas().stream().filter(t -> t.getStock() > 0).toList().size() > 0).toList();
	}
	
	/**
     * Lista productos cuya categoría es "Hombre" y tienen stock disponible.
     *
     * @return lista de productos para hombres
     */
	@Override
	public List<Producto> listarProductosHombres() {
		List<Producto> productosh = listarVistaProductos()
	            .stream()
	            .filter(a -> a.getSubcategoria() != null &&
	                         a.getSubcategoria().getCategoria().getNombre().equals("Hombre"))
	            .toList();
		return productosh;
	}
	
	/**
     * Lista productos cuya categoría es "Mujer" y tienen stock disponible.
     *
     * @return lista de productos para mujeres
     */
	@Override
	public List<Producto> listarProductosMujeres() {
		List<Producto> productos = listarVistaProductos()
	            .stream()
	            .filter(a -> a.getSubcategoria() != null &&
	                         a.getSubcategoria().getCategoria().getNombre().equals("Mujer"))
	            .toList();
		return productos;
	}
	
	 /**
     * Lista productos cuya categoría es "Accesorios" y tienen stock disponible.
     *
     * @return lista de productos tipo accesorios
     */
	@Override
	public List<Producto> listarProductosAccesorios() {
		List<Producto> productos = listarVistaProductos()
	            .stream()
	            .filter(a -> a.getSubcategoria() != null &&
	                         a.getSubcategoria().getCategoria().getNombre().equals("Accesorios"))
	            .toList();
		return productos;
	}
	
	/**
     * Valida si un producto nuevo es válido para ser creado.
     *
     * <p>No permite crear dos productos con el mismo nombre dentro de la misma subcategoría.</p>
     *
     * @param productoDTO DTO con la información a validar
     * @return {@code true} si es válido, {@code false} si ya existe un producto con el mismo nombre y subcategoría
     */
	@Override
	public boolean validarProducto(ProductoDTO productoDTO) {
		Producto producto = productoRepository.findByNombre(productoDTO.getNombre());
		if (producto == null)
			return true;
		if (producto != null) {
			Subcategoria subcategoria = subcategoriaRepository.findById(productoDTO.getSubcategoria()).orElseThrow();
			if (subcategoria.equals(producto.getSubcategoria())) {
				return false;
			}
		}
		return true;
	}
	
	/**
     * Valida si un producto puede ser actualizado sin generar duplicados.
     *
     * <p>Se permite el mismo nombre si pertenece al mismo producto y subcategoría.</p>
     *
     * @param productoDTO DTO con los datos del producto a validar
     * @return {@code true} si la actualización es válida, {@code false} si generaría un duplicado
     */
	@Override
	public boolean validarProductoActualizar(ProductoDTO productoDTO) {
		Producto producto = productoRepository.findByNombre(productoDTO.getNombre());
		if (producto == null)
			return true;
		
		if (producto.getId().equals(productoDTO.getId())) {
			return true;
		}
		
		if (producto.getSubcategoria().getId().equals(productoDTO.getSubcategoria()))
			return false;
            
		
		return true;
	}
	
	/**
     * Verifica si un producto existe dado su ID.
     *
     * @param id identificador del producto
     * @return {@code true} si existe, {@code false} en caso contrario
     */
	@Override
	public boolean existProducto(Long id) {
		Producto producto = productoRepository.findById(id).orElseThrow();
		if (producto != null) {
			return true;
		}
		return false;
	}
}
