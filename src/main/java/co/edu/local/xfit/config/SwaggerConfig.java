package co.edu.local.xfit.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;


/**
 * Configuración de Swagger/OpenAPI para la documentación de la API REST
 * de la aplicación XFit.
 * <p>
 * Esta clase define un bean que genera la configuración principal de
 * documentación utilizando la especificación OpenAPI 3. La documentación
 * generada permite visualizar, probar y comprender todos los endpoints
 * disponibles dentro del sistema.
 * </p>
 *
 * <h2>Propósito</h2>
 * <ul>
 *   <li>Proveer documentación interactiva mediante Swagger UI.</li>
 *   <li>Configurar información base de la API como título, descripción y versión.</li>
 *   <li>Ofrecer metadatos adicionales como contacto, licencia y términos de uso.</li>
 * </ul>
 *
 * <p>
 * Para acceder a la documentación, se utiliza normalmente:
 * <ul>
 *   <li><code>/swagger-ui.html</code></li>
 *   <li><code>/swagger-ui/index.html</code></li>
 *   <li><code>/v3/api-docs</code></li>
 * </ul>
 * </p>
 *
 * @author  Miguel Medina Diaz
 * @version 1.0
 * @since 1.0
 */
@Configuration
public class SwaggerConfig {

	
	/**
     * Crea y configura un objeto {@link OpenAPI} que define la documentación
     * principal del proyecto. Incluye información relevante como:
     * <ul>
     *   <li>Nombre de la API</li>
     *   <li>Descripción general del sistema</li>
     *   <li>Versión del servicio</li>
     *   <li>Datos de contacto</li>
     *   <li>Términos de uso</li>
     *   <li>Licencia del proyecto</li>
     * </ul>
     *
     * @return un objeto {@link OpenAPI} completamente configurado para ser usado por Swagger UI.
     */
	@Bean
	public OpenAPI customOpenAPI() {
		return new OpenAPI().info(new Info().title("API de Gestión de Productos").version("1.0.0").description(
				"Esta API permite gestionar productos, incluyendo selección, creación, actualización y eliminación de registros.")
				.termsOfService("http://algo.com/terminos")
				.contact(new io.swagger.v3.oas.models.info.Contact().name("Miguel Medina Diaz")
						.email("u20241220879@usco.edu.co").url("http://localhost:8080"))
				.license(new io.swagger.v3.oas.models.info.License().name("Licencia MIT")
						.url("http://opensource.org/licenses/MIT")));
	}
}
