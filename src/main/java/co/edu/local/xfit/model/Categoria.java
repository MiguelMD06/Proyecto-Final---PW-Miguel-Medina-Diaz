package co.edu.local.xfit.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Representa una categoría dentro del sistema. Las categorías permiten agrupar
 * y clasificar productos de una manera general, y cada una puede contener
 * múltiples subcategorías asociadas.
 *
 * <p>Esta entidad está mapeada a la tabla {@code categorias} en la base de datos.</p>
 *
 * <p>Anotaciones principales:</p>
 * <ul>
 *     <li>{@code @Entity}: Indica que esta clase es una entidad JPA.</li>
 *     <li>{@code @Table}: Especifica el nombre de la tabla asociada.</li>
 *     <li>{@code @OneToMany}: Define la relación uno-a-muchos con {@link Subcategoria}.</li>
 *     <li>{@code @JsonIgnore}: Evita la serialización recursiva en respuestas JSON.</li>
 *     <li>{@code @Data}, {@code @AllArgsConstructor}, {@code @NoArgsConstructor}: Anotaciones Lombok para generar código boilerplate.</li>
 * </ul>
 *
 * <p>Una categoría puede representar grupos como "Ropa", "Accesorios", "Calzado", etc.</p>
 *
 * @author  Miguel Medina Diaz
 * @version 1.0
 */
@Entity
@Table(name = "categorias")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Categoria {

	/**
     * Identificador único de la categoría.
     * <p>Se genera automáticamente mediante estrategia {@code IDENTITY}.</p>
     */
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

	/**
     * Nombre de la categoría.
     * <p>Este campo es obligatorio y tiene un límite máximo de 50 caracteres.</p>
     */
    @Column(nullable = false, length = 50)
    private String nombre;

    /**
     * Lista de subcategorías asociadas a esta categoría.
     * <p>La relación es bidireccional y mapeada por el atributo
     * {@code categoria} en {@link Subcategoria}.</p>
     *
     * <p>La anotación {@code @JsonIgnore} evita problemas de serialización
     * debido a referencias circulares.</p>
     */
    @OneToMany(mappedBy = "categoria", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Subcategoria> subcategorias;
	
}
