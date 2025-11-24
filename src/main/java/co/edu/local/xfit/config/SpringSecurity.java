package co.edu.local.xfit.config;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import co.edu.local.xfit.services.UsuarioServicio;

/**
 * Configuración principal de seguridad para la aplicación XFit.
 * <p>
 * Esta clase define la integración entre Spring Security y el módulo de usuarios
 * del sistema. Configura la autenticación mediante un proveedor basado en la base
 * de datos ({@link DaoAuthenticationProvider}) y establece las reglas de autorización,
 * rutas públicas, rutas protegidas, login, logout y manejo de errores.
 * </p>
 *
 * <p>
 * La anotación {@link EnableWebSecurity} habilita la seguridad web en el proyecto,
 * permitiendo personalizar las reglas de acceso mediante {@link SecurityFilterChain}.
 * </p>
 * 
 * <h2>Características principales</h2>
 * <ul>
 *     <li>Autenticación basada en un servicio personalizado de usuarios.</li>
 *     <li>Codificación segura de contraseñas mediante {@link PasswordEncoder}.</li>
 *     <li>Protección de rutas según el rol del usuario autenticado.</li>
 *     <li>Login y logout personalizados.</li>
 *     <li>Página de error para accesos denegados.</li>
 * </ul>
 *
 * @author  Miguel Medina Diaz
 * @version 1.0
 * @since 1.0
 */
@Configuration
@EnableWebSecurity
public class SpringSecurity{

	
	/**
     * Servicio encargado de la gestión de usuarios y carga de detalles
     * para el proceso de autenticación.
     */
		@Autowired
		private UsuarioServicio usuarioServicio;
		
		
		/**
	     * Codificador de contraseñas usado por el sistema de autenticación.
	     * Es inyectado desde la configuración {@link co.edu.local.xfit.config.PasswordEncoderConfig}.
	     */
		@Autowired
		private PasswordEncoder passwordEncoder;
		
		/**
	     * Configura el proveedor de autenticación basado en DAO, el cual utiliza
	     * un servicio personalizado para obtener los detalles del usuario y un
	     * codificador de contraseñas seguro.
	     * <p>
	     * Este proveedor permite validar credenciales directamente desde la base de datos.
	     * </p>
	     *
	     * @return un bean de tipo {@link DaoAuthenticationProvider} configurado con el
	     *         servicio de usuarios y el password encoder.
	     */
		@Bean
		public DaoAuthenticationProvider authenticationProvider() {
			DaoAuthenticationProvider auth = new DaoAuthenticationProvider();
			auth.setUserDetailsService(usuarioServicio);
			auth.setPasswordEncoder(passwordEncoder);
			return auth;
		}
		
		/**
	     * Configura las reglas de seguridad, autenticación y control de acceso de la aplicación.
	     * <p>
	     * Entre las configuraciones principales se incluyen:
	     * </p>
	     * <ul>
	     *   <li>Acceso público a recursos estáticos y rutas públicas.</li>
	     *   <li>Acceso restringido a rutas administrativas para usuarios con rol ADMIN.</li>
	     *   <li>Formulario de inicio de sesión personalizado mediante <code>/login</code>.</li>
	     *   <li>Redirección dinámica al acceder correctamente según el usuario.</li>
	     *   <li>Configuración de cierre de sesión seguro.</li>
	     *   <li>Página personalizada de error por acceso denegado (<code>/403</code>).</li>
	     * </ul>
	     *
	     * @param http objeto {@link HttpSecurity} usado para definir filtros, reglas
	     *             de autorización, login, logout y manejo de excepciones.
	     * @return un {@link SecurityFilterChain} con toda la configuración de seguridad construida.
	     * @throws Exception si ocurre un error al construir la configuración de seguridad.
	     */
		@Bean
	    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
	        http
	            .authenticationProvider(authenticationProvider()) 
	            .authorizeHttpRequests(auth -> auth
	                .requestMatchers("/images/**","/css/**", "/js/**","/","/public/**","/usuario/**","/registro","/uploads/**","/api/**").permitAll() 
	                .requestMatchers("/admin/**","/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html").hasRole("ADMIN")
	                .anyRequest().authenticated()                                  
	            )
	            .formLogin(form -> form
		                .loginPage("/login")           
		                .defaultSuccessUrl("/acceder", true)
		                .permitAll()
	            )
	            .logout(logout -> logout
	                .logoutUrl("/logout")
	                .logoutSuccessUrl("/")
	                .permitAll()
	            ).exceptionHandling(exception -> exception.accessDeniedPage("/403"));

	        return http.build();
	    }
}
