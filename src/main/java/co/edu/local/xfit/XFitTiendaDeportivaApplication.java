package co.edu.local.xfit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


/**
 * Clase principal de la aplicación XFitTiendaDeportiva.
 * <p>
 * Esta clase inicia la aplicación Spring Boot para la tienda deportiva XFit.
 * Se encarga de arrancar el contexto de Spring, escanear los componentes,
 * configurar las dependencias y ejecutar el servidor embebido.
 * </p>
 *
 * <p>
 * La anotación {@link SpringBootApplication} agrupa:
 * <ul>
 *     <li>{@code @Configuration}: indica que esta clase contiene configuración de Spring.</li>
 *     <li>{@code @EnableAutoConfiguration}: habilita la configuración automática de Spring Boot.</li>
 *     <li>{@code @ComponentScan}: permite buscar componentes, servicios y controladores.</li>
 * </ul>
 * </p>
 *
 * @author  
 * @version 1.0
 * @since 1.0
 */
@SpringBootApplication
public class XFitTiendaDeportivaApplication {

	/**
     * Método principal que actúa como punto de entrada de la aplicación.
     * <p>
     * Utiliza {@link SpringApplication#run(Class, String...)} para iniciar
     * el contexto de Spring y lanzar la aplicación.
     * </p>
     *
     * @param args argumentos de línea de comandos que se pueden pasar al iniciar la aplicación.
     */
	public static void main(String[] args) {
		SpringApplication.run(XFitTiendaDeportivaApplication.class, args);
	}

}
