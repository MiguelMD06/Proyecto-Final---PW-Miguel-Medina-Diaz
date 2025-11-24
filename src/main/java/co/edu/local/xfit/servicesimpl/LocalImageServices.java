package co.edu.local.xfit.servicesimpl;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import co.edu.local.xfit.services.ImageService;

/**
 * Implementación del servicio {@link ImageService} para el almacenamiento 
 * local de archivos de imagen dentro del sistema XFit.
 * <p>
 * Esta clase guarda imágenes en un directorio local del servidor
 * y genera una URL pública accesible desde el frontend.
 * </p>
 *
 * <h3>Características principales:</h3>
 * <ul>
 *   <li>Valida que el archivo no esté vacío.</li>
 *   <li>Crea el directorio de almacenamiento si aún no existe.</li>
 *   <li>Genera nombres únicos mediante UUID para evitar colisiones.</li>
 *   <li>Devuelve una URL accesible para ser usada en el cliente.</li>
 * </ul>
 * 
 * @author Miguel Medina Diaz
 * @version 1.0
 */
@Service
public class LocalImageServices implements ImageService{

	/**
     * Directorio base donde se almacenan las imágenes subidas.
     * Se crea automáticamente si no existe.
     */
	private final String uploadDir = "uploads/images/";

	/**
     * Guarda un archivo de imagen en el sistema de archivos local y genera una 
     * URL pública accesible para el cliente.
     *
     * <p>
     * El archivo se almacena en el directorio configurado y su nombre se reemplaza 
     * por un identificador único para prevenir conflictos con otros archivos.
     * </p>
     *
     * @param file Archivo de imagen recibido desde el cliente.
     * @return La URL relativa donde se podrá acceder a la imagen.
     * @throws RuntimeException Si el archivo está vacío o ocurre un error al guardar.
     */
    @Override
    public String save(MultipartFile file) {
        if (file.isEmpty()) {
            throw new RuntimeException("El archivo está vacío");
        }

        // Crear directorio si no existe
        File directory = new File(uploadDir);
        if (!directory.exists()) {
            directory.mkdirs();
        }

        // Generar nombre único
        String ext = file.getOriginalFilename()
                .substring(file.getOriginalFilename().lastIndexOf("."));
        String fileName = UUID.randomUUID() + ext;

        // Construir ruta final
        Path path = Paths.get(uploadDir + fileName);

        try {
            Files.copy(file.getInputStream(), path);
        } catch (IOException e) {
            throw new RuntimeException("Error guardando la imagen", e);
        }

        // URL expuesta al cliente
        return "/uploads/" + fileName;
    }

	    
	
}
