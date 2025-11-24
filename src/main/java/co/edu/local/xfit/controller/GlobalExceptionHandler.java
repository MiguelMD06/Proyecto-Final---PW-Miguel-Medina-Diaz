package co.edu.local.xfit.controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/**
 * Clase que gestiona excepciones globales dentro de la aplicación.
 * <p>
 * Esta clase utiliza la anotación {@link ControllerAdvice}, lo que permite
 * interceptar y manejar excepciones lanzadas desde cualquier controlador
 * dentro del proyecto. De esta manera, se centraliza la gestión de errores 
 * y se proporciona una experiencia de usuario más coherente.
 * </p>
 *
 * <p>
 * Cada método marcado con {@link ExceptionHandler} se ejecuta cuando ocurre
 * una excepción del tipo especificado, permitiendo enviar una vista 
 * personalizada con un mensaje informativo.
 * </p>
 * 
 * <p><strong>Beneficios de este manejador global:</strong></p>
 * <ul>
 *     <li>Centraliza la gestión de errores.</li>
 *     <li>Evita repetir código de manejo de excepciones en cada controlador.</li>
 *     <li>Facilita el envío de vistas personalizadas para distintos tipos de errores.</li>
 * </ul>
 * 
 * @author Miguel Medina Diaz
 */
@ControllerAdvice
public class GlobalExceptionHandler {

	

	/**
     * Maneja cualquier excepción que no tenga un controlador específico.
     * <p>
     * Este método captura todas las excepciones del tipo {@code Exception},
     * mostrando una vista personalizada con el mensaje del error.
     * </p>
     *
     * @param ex    La excepción capturada.
     * @param model El modelo utilizado para enviar información a la vista.
     * @return El nombre de la plantilla con el mensaje de error general
     *         (por ejemplo, {@code error/error-general.html}).
     */
    @ExceptionHandler(Exception.class)
    public String handleGeneralException(Exception ex, Model model) {
        model.addAttribute("mensaje", ex.getMessage());
        return "error/error-general"; // Pagina personalizada
    }

    /**
     * Maneja excepciones del tipo {@code NullPointerException}.
     * <p>
     * Este método se activa cuando se produce un acceso indebido a una
     * referencia nula en la aplicación. Se muestra una vista con un mensaje
     * genérico para evitar exponer detalles técnicos al usuario.
     * </p>
     *
     * @param ex    La excepción {@code NullPointerException} capturada.
     * @param model El modelo utilizado para pasar datos a la vista.
     * @return El nombre de la plantilla con un mensaje específico para
     *         errores de referencia nula (por ejemplo, {@code error/error-null.html}).
     */
    @ExceptionHandler(NullPointerException.class)
    public String handleNullPointer(NullPointerException ex, Model model) {
        model.addAttribute("mensaje", "Se produjo un error interno en la aplicación.");
        return "error/error-null";
    }
}
