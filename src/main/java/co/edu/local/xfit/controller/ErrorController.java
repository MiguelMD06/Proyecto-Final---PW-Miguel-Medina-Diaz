package co.edu.local.xfit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controlador encargado de manejar la visualización de una página de error
 * genérica asociada a la ruta <strong>/403</strong>.
 * <p>
 * Este controlador se activa cuando el usuario intenta acceder a un recurso
 * para el cual no posee permisos suficientes, lo que usualmente corresponde
 * a un código de estado HTTP <strong>403 – Prohibido</strong>.
 * </p>
 *
 * <p>
 * La vista retornada es un archivo HTML (por ejemplo, {@code error.html})
 * encargado de mostrar un mensaje amigable al usuario sobre la restricción
 * de acceso.
 * </p>
 * 
 * @author Miguel Medina Diaz
 */
@Controller
public class ErrorController {

	/**
     * Maneja las solicitudes dirigidas a la ruta {@code /403} y retorna
     * una vista genérica de error.
     *
     * @return El nombre de la plantilla HTML a mostrar cuando ocurre un
     *         error de acceso prohibido (generalmente {@code error.html}).
     */
	@GetMapping("/403")
	public String mostrarError() {
		return "error";
	}
}
