package co.edu.local.xfit.config;

import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;


/**
 * Configuración de manejo de recursos estáticos para la aplicación XFit.
 * <p>
 * Esta clase permite exponer archivos almacenados en el servidor (como imágenes
 * subidas por los usuarios) a través de rutas accesibles desde el navegador.
 * </p>
 *
 * <p>
 * Implementa {@link WebMvcConfigurer} para agregar un manejador de recursos
 * personalizado que mapea la ruta pública <code>/uploads/**</code> hacia el
 * directorio físico configurado mediante la propiedad <code>app.upload.dir</code>.
 * </p>
 *
 * <h2>Funcionalidad</h2>
 * <ul>
 *   <li>Permite servir archivos desde el sistema de archivos del servidor.</li>
 *   <li>Expone el directorio donde se guardan las imágenes o documentos subidos.</li>
 *   <li>Genera rutas accesibles como <code>http://localhost:8080/uploads/nombre.png</code>.</li>
 * </ul>
 *
 * <p>
 * El directorio físico se obtiene desde el archivo <code>application.properties</code>
 * mediante:
 * </p>
 * <pre>
 * app.upload.dir=/ruta/de/subidas
 * </pre>
 *
 * @author  Miguel Medina Diaz
 * @version 1.0
 * @since 1.0
 */
@Configuration
public class WebConfig implements WebMvcConfigurer{

	
	 /**
     * Ruta base donde se almacenan los archivos subidos por los usuarios.
     * <p>
     * Este valor se inyecta desde el archivo de configuración de la aplicación
     * mediante la propiedad <code>app.upload.dir</code>.
     * </p>
     */
	@Value("${app.upload.dir}")
    private String uploadDir;

	/**
     * Configura los manejadores de recursos estáticos para exponer archivos del servidor.
     * <p>
     * Mapea la ruta pública <code>/uploads/**</code> a un directorio físico del sistema,
     * permitiendo acceder a archivos mediante una URL.
     * </p>
     *
     * @param registry el registro de manejadores de recursos proporcionado por Spring MVC.
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {

        String uploadPath = Paths.get(uploadDir).toAbsolutePath().toString();

        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:" + uploadPath + "/");
    }
}
