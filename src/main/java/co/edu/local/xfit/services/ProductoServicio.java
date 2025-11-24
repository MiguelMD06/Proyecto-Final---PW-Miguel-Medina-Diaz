package co.edu.local.xfit.services;

import java.util.List;

import co.edu.local.xfit.dto.ProductoDTO;
import co.edu.local.xfit.model.Producto;

/**
 * Servicio encargado de gestionar las operaciones relacionadas con los productos
 * dentro del sistema XFit.
 * <p>
 * Esta interfaz define los métodos responsables de la administración completa de 
 * los productos, incluyendo su creación, actualización, eliminación, consulta 
 * individual y listado general o filtrado por categorías.
 * </p>
 *
 * <p>Las funcionalidades incluyen:</p>
 * <ul>
 *   <li>Registrar nuevos productos.</li>
 *   <li>Actualizar información de productos existentes.</li>
 *   <li>Eliminar productos por su identificador.</li>
 *   <li>Obtener productos por ID.</li>
 *   <li>Listar productos por categorías específicas (hombres, mujeres, accesorios).</li>
 *   <li>Validar información de productos antes de su persistencia.</li>
 * </ul>
 *
 * @author Miguel Medina Diaz
 * @version 1.0
 */
public interface ProductoServicio {

	/**
     * Obtiene un producto existente a partir de su ID.
     *
     * @param id Identificador único del producto.
     * @return El objeto {@link Producto} encontrado o {@code null} si no existe.
     */
	public Producto obtenerProducto(Long id);
	/**
     * Crea un nuevo producto en la base de datos a partir de un DTO.
     * <p>
     * La implementación debe encargarse de mapear el DTO a la entidad,
     * validar sus datos y persistirlo.
     * </p>
     *
     * @param productoDTO Objeto {@link ProductoDTO} con los datos del nuevo producto.
     * @return El objeto {@link Producto} creado.
     * @throws IllegalArgumentException Si los datos proporcionados no son válidos.
     */
	public Producto crearProducto(ProductoDTO productoDTO);
	/**
     * Actualiza un producto existente en la base de datos.
     *
     * @param productoDTO Objeto {@link ProductoDTO} que contiene los datos a actualizar,
     *                    incluyendo el ID del producto.
     * @return El objeto {@link Producto} actualizado.
     * @throws IllegalArgumentException Si el DTO contiene información inválida.
     */
	public Producto actualizarProducto(ProductoDTO productoDTO);
	/**
     * Elimina un producto de la base de datos mediante su identificador.
     *
     * @param id Identificador único del producto a eliminar.
     */
	public void eliminarProducto(Long id);
	/**
     * Lista todos los productos registrados en la base de datos.
     *
     * @return Lista de objetos {@link Producto}. Si no existen, retorna una lista vacía.
     */
	public List<Producto> listarProductos();
	/**
     * Lista los productos disponibles para mostrar en la vista principal del sistema.
     * <p>
     * Dependiendo de la implementación, esta lista puede aplicar filtros especiales
     * como disponibilidad, stock o visibilidad.
     * </p>
     *
     * @return Lista de productos visibles.
     */
	public List<Producto> listarVistaProductos();
	/**
     * Lista los productos categorizados como ropa para hombres.
     *
     * @return Lista de productos correspondientes a la categoría de hombres.
     */
	public List<Producto> listarProductosHombres();
	/**
     * Lista los productos categorizados como ropa para mujeres.
     *
     * @return Lista de productos correspondientes a la categoría de mujeres.
     */
	public List<Producto> listarProductosMujeres();
	 /**
     * Lista los productos categorizados como accesorios deportivos.
     *
     * @return Lista de productos correspondientes a la categoría de accesorios.
     */
	public List<Producto> listarProductosAccesorios();
	
	// --------------------------
    // VALIDACIONES
    // --------------------------

    /**
     * Valida los datos de un producto antes de su creación.
     * <p>
     * La verificación puede incluir validación de campos nulos, rangos de precio,
     * duplicados, existencia de la subcategoría, entre otros.
     * </p>
     *
     * @param productoDTO Objeto {@link ProductoDTO} con los datos a validar.
     * @return {@code true} si los datos son válidos, {@code false} en caso contrario.
     */
	public boolean validarProducto(ProductoDTO productoDTO);
	/**
     * Valida la información de un producto antes de actualizarlo.
     *
     * @param productoDTO Objeto {@link ProductoDTO} con los datos a validar,
     *                    incluyendo el ID del producto.
     * @return {@code true} si los datos son válidos, {@code false} en caso contrario.
     */
	public boolean validarProductoActualizar(ProductoDTO productoDTO);
	/**
     * Verifica si un producto existe en la base de datos mediante su ID.
     *
     * @param id Identificador del producto.
     * @return {@code true} si el producto existe, {@code false} si no.
     */
	public boolean existProducto(Long id);
}
