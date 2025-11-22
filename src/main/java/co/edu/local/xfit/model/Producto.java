package co.edu.local.xfit.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "productos", uniqueConstraints = @UniqueConstraint(columnNames = {"nombre", "subcategoria_id"}))
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Producto {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String nombre;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    private String imageUrl;

    @Column(nullable = false)
    private Boolean visible = true;

    @ManyToOne
    @JoinColumn(name = "subcategoria_id", nullable = false)
    private Subcategoria subcategoria;

    @OneToMany(mappedBy = "producto", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TallaStock> tallas = new ArrayList<>();

	public Producto(String nombre, String descripcion, BigDecimal price, String imageUrl, Boolean visible,
			Subcategoria subcategoria, List<TallaStock> tallas) {
		super();
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.price = price;
		this.imageUrl = imageUrl;
		this.visible = visible;
		this.subcategoria = subcategoria;
		this.tallas = tallas;
	}
	
    
	
}
