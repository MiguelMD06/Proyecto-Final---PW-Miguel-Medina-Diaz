package co.edu.local.xfit.controller;

import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;

/**
 * Controlador personalizado para gestionar errores dentro de la aplicación.
 * <p>
 * Este controlador intercepta las solicitudes dirigidas a la ruta {@code /error}
 * y retorna vistas específicas dependiendo del código de estado HTTP asociado
 * al error ocurrido.
 * </p>
 *
 * <p>
 * Permite manejar de forma personalizada errores comunes como:
 * <ul>
 *     <li><strong>404</strong> – Página no encontrada</li>
 *     <li><strong>403</strong> – Acceso prohibido</li>
 *     <li><strong>500</strong> – Error interno del servidor</li>
 * </ul>
 * Cualquier otro tipo de error retornará una vista genérica.
 * </p>
 *
 * Implementa {@link ErrorController} de Spring Boot.
 * 
 * @author Miguel Medina Diaz
 */
@Controller
public class CustomErrorController implements ErrorController{
	
    /**
     * Maneja los errores generados por la aplicación redirigiendo al usuario
     * a una página de error personalizada según el código de estado HTTP.
     *
     * @param request Objeto {@link HttpServletRequest} que contiene información
     *                sobre el error generado, incluyendo el atributo
     *                {@link RequestDispatcher#ERROR_STATUS_CODE}.
     * @return El nombre de la vista correspondiente a la página de error:
     *         <ul>
     *             <li>{@code error/404} si el código es 404</li>
     *             <li>{@code error/403} si el código es 403</li>
     *             <li>{@code error/500} si el código es 500</li>
     *             <li>{@code error/error} para cualquier otro tipo de error</li>
     *         </ul>
     */
	@RequestMapping("/error")
    public String handleError(HttpServletRequest request) {

        Object status = request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);

        if (status != null) {
            int statusCode = Integer.parseInt(status.toString());

            // ERROR 404 – Página no encontrada
            if (statusCode == 404) {
                return "error/404";
            }
            // ERROR 403 – Prohibido
            else if (statusCode == 403) {
                return "error/403";
            }
            // ERROR 500 – Error interno
            else if (statusCode == 500) {
                return "error/500";
            }
        }

        // Error genérico
        return "error/error";
    }
}
