package co.edu.local.xfit.dto;

import java.math.BigDecimal;
import java.util.List;

import co.edu.local.xfit.model.TallaStock;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductoDTO {

	private Long id;

    private String nombre;

    private String descripcion;

    private BigDecimal precio;

    private String imageUrl;

    private Boolean visible = true;

    private Long subcategoria;

    private List<TallaStock> tallas;

	public ProductoDTO(String nombre, String descripcion, BigDecimal precio, String imageUrl, Long subcategoria,
			List<TallaStock> tallas) {
		super();
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.precio = precio;
		this.imageUrl = imageUrl;
		this.subcategoria = subcategoria;
		this.tallas = tallas;
	}

	public ProductoDTO(String nombre, Long subcategoria, BigDecimal precio, String descripcion) {
		super();
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.precio = precio;
		this.subcategoria = subcategoria;
	}
	
	
	
    
	
}
