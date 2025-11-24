package co.edu.local.xfit.services;

import org.springframework.web.multipart.MultipartFile;

/**
 * Servicio encargado de gestionar la carga y almacenamiento de archivos de imagen.
 * <p>
 * Esta interfaz define las operaciones necesarias para recibir un archivo,
 * procesarlo y almacenarlo, retornando posteriormente una URL pública que
 * permita acceder a la imagen.
 * </p>
 *
 * <p>Las implementaciones pueden almacenar la imagen de distintas formas, tales como:</p>
 * <ul>
 *     <li>Sistema de archivos local</li>
 *     <li>Servicios en la nube (AWS S3, Cloudinary, Firebase, etc.)</li>
 *     <li>Bases de datos (no recomendado para archivos grandes)</li>
 * </ul>
 *
 * @author Miguel Medina Diaz
 * @version 1.0
 */
public interface ImageService {

	/**
     * Guarda un archivo de imagen y retorna la URL pública asociada.
     * <p>
     * La implementación se encarga de validar el archivo, almacenarlo en la
     * ubicación configurada y generar una URL accesible públicamente.
     * </p>
     *
     * @param file Archivo de tipo {@link MultipartFile} recibido usualmente desde
     *             peticiones HTTP con contenido multimedia.
     * @return Una cadena con la URL pública donde se puede acceder a la imagen almacenada.
     * @throws IllegalArgumentException Si el archivo es nulo o no cumple con el formato esperado.
     */
    String save(MultipartFile file);

}
