package co.edu.local.xfit.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Representa la entidad {@code Pedido} dentro del sistema XFit.
 * Un pedido corresponde a la compra realizada por un usuario e incluye
 * información relacionada con el total de la compra, su fecha de creación,
 * última actualización y los detalles asociados a los productos adquiridos.
 *
 * <p>Esta entidad se relaciona con:
 * <ul>
 *   <li>{@link Usuario}: cada pedido pertenece a un usuario.</li>
 *   <li>{@link PedidoDetalles}: un pedido contiene una lista de detalles de productos.</li>
 * </ul>
 *
 * Las fechas de creación y actualización se gestionan automáticamente mediante
 * los métodos anotados con {@code @PrePersist} y {@code @PreUpdate}.
 * 
 * @author Miguel Medina Diaz
 * @version 1.0
 */
@Entity
@Table(name = "pedidos")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Pedido {

	/** Identificador único del pedido (clave primaria). */
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

	/**
     * Usuario al que pertenece el pedido.
     * Representa una relación muchos-a-uno.
     */
	@ManyToOne
	@JoinColumn(name = "usuario_id")
	private Usuario usuario;

	/**
     * Total monetario del pedido.
     * Se almacena con precisión 12 y escala 2 para valores decimales.
     */
    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal total;

    /** Fecha en que se creó el pedido. Se asigna automáticamente. */
    private LocalDateTime fechaCreacion;
    
    /** Fecha de la última actualización del pedido. Se asigna automáticamente. */
    private LocalDateTime fechaActualizacion;

    /**
     * Asigna automáticamente las fechas de creación y actualización antes de persistir el registro.
     */
    @PrePersist
    public void prePersist() {
        fechaCreacion = LocalDateTime.now();
        fechaActualizacion = LocalDateTime.now();
    }

    /**
     * Actualiza la fecha de modificación antes de realizar un update.
     */
    @PreUpdate
    public void preUpdate() {
        fechaActualizacion = LocalDateTime.now();
    }

    /**
     * Lista de detalles del pedido.
     * Relación uno-a-muchos. Cada detalle representa un producto adquirido.
     */
    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL)
    private List<PedidoDetalles> items;
    
    
}
