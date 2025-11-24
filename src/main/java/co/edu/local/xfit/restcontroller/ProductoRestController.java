package co.edu.local.xfit.restcontroller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.edu.local.xfit.dto.ProductoDTO;
import co.edu.local.xfit.model.Producto;
import co.edu.local.xfit.services.ProductoServicio;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

/**
 * Controlador REST encargado de gestionar las operaciones relacionadas con
 * los productos dentro del sistema XFit.
 *
 * <p>Este controlador administra la creación, actualización, consulta y 
 * eliminación de productos exclusivamente para usuarios con rol ADMIN.  
 * Proporciona endpoints REST que interactúan con {@link ProductoServicio} para
 * realizar operaciones sobre la capa de persistencia.</p>
 *
 * <p>Las respuestas están encapsuladas en {@link ResponseEntity}, lo que permite
 * manejar códigos HTTP apropiados según el resultado de la operación.</p>
 *
 * @author Miguel Medina Diaz
 * @version 1.0
 */
@RestController
@RequestMapping("/api/admin/productos")
@Tag(name = "Productos", description = "API para gestión de productos, debes estar Logueado como ADMIN para esto")
public class ProductoRestController {

	@Autowired
	private ProductoServicio productoServicio;
	
	/**
     * Obtiene un producto según su identificador único.
     *
     * @param id ID del producto a consultar.
     * @return {@link ResponseEntity} con el producto encontrado o un código
     *         {@code 404 Not Found} si no existe.
     */
	@Operation(summary = "Obtener un producto", description = "Permite obtener los datos de un producto existente en la base de datos mediante su ID.")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Producto obtenido exitosamente"),
			@ApiResponse(responseCode = "404", description = "Producto no encontrado"),
			@ApiResponse(responseCode = "400", description = "Solicitud inválida") })
	@GetMapping("/{id}")
	public ResponseEntity<ProductoDTO> selectProduct(@Parameter(description = "ID del producto que se va a buscar", required = true) @PathVariable Long id ){
		Producto producto = productoServicio.obtenerProducto(id);
		if (producto == null) {
			return new ResponseEntity<ProductoDTO>(new ProductoDTO(), HttpStatus.NOT_FOUND);
		}
		ProductoDTO productoDTO = new ProductoDTO();
		productoDTO.setNombre(producto.getNombre());
		productoDTO.setId(producto.getId());
		productoDTO.setDescripcion(producto.getDescripcion());
		productoDTO.setPrecio(producto.getPrice());
		productoDTO.setSubcategoria(producto.getSubcategoria().getId());
		productoDTO.setTallas(producto.getTallas());
		return new ResponseEntity<ProductoDTO>(productoDTO, HttpStatus.OK);
	}
	
	/**
     * Obtiene la lista completa de productos registrados.
     *
     * @return Lista de productos almacenados en la base de datos.
     */
	@Operation(summary = "Obtener todos los Productos", description = "Permite obtener una lista de los productos existentes en la base de datos.")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Productos obtenidos exitosamente"),
			@ApiResponse(responseCode = "400", description = "Solicitud inválida") })
	@GetMapping
	public List<Producto> listProduct(){
		return productoServicio.listarProductos();
	}
		
	/**
     * Crea un nuevo producto a partir de un objeto {@link ProductoDTO}.
     *
     * @param productoDTO Datos del producto a crear.
     * @return {@link ResponseEntity} con el producto creado o un código
     *         {@code 400 Bad Request} si la validación falla.
     */
	@Operation(summary = "Crear un producto", description = "Permite crear un producto en la base de datos.")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Producto creado exitosamente"),
	@ApiResponse(responseCode = "400", description = "Solicitud inválida o Datos del Producto inválidos") })
	@PostMapping
	public ResponseEntity<Producto> createProduct(@Validated @RequestBody @Parameter(description = "Entidad ProductoDTO con los datos del producto a crear SIN ID.", required = true) ProductoDTO productoDTO ){
		if (productoServicio.validarProducto(productoDTO)){
			return new ResponseEntity<Producto>(productoServicio.crearProducto(productoDTO), HttpStatus.CREATED);			
		}
		return new ResponseEntity<Producto>(new Producto(), HttpStatus.BAD_REQUEST);
	}
	
	/**
     * Actualiza un producto existente utilizando un objeto {@link ProductoDTO}.
     *
     * @param productoDTO Datos del producto a actualizar, incluyendo su ID.
     * @return {@link ResponseEntity} con el producto actualizado o un código
     *         {@code 400 Bad Request} si los datos no son válidos.
     */
	@Operation(summary = "Actualizar un producto", description = "Permite actualizar un producto en la base de datos.")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Producto actualizado exitosamente"),
	@ApiResponse(responseCode = "400", description = "Solicitud inválida o Datos del producto inválidos") })
	@PutMapping
	public ResponseEntity<Producto> updateProduct(@Validated @RequestBody @Parameter(description = "Entidad ProductoDTO con los datos del producto a actualizar CON ID.", required = true) ProductoDTO productoDTO){
		if (productoServicio.validarProductoActualizar(productoDTO)) {
			return new ResponseEntity<Producto>(productoServicio.actualizarProducto(productoDTO), HttpStatus.OK);			
		}else {
			return new ResponseEntity<Producto>(new Producto(), HttpStatus.BAD_REQUEST);
		}
	}
	
	/**
     * Elimina un producto de la base de datos según su ID.
     *
     * @param id Identificador del producto a eliminar.
     */
	@Operation(summary = "Eliminar un producto", description = "Permite eliminar un producto en la base de datos.")
	@ApiResponses(value = { @ApiResponse(responseCode = "200", description = "Producto eliminado exitosamente")})
	@DeleteMapping("/{id}")
	public void deleteProduct( @Parameter(description = "Id del Producto a eliminar", required = true) @PathVariable Long id) {
		productoServicio.eliminarProducto(id);
	}
		
		
		

	
}
