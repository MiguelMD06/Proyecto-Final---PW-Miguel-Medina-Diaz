package co.edu.local.xfit.dto;


import co.edu.local.xfit.model.Producto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Data
public class TallaStockDTO {

	private Long id;

    private String talla;

    private Integer stock = 0;

    private Producto producto;
}
