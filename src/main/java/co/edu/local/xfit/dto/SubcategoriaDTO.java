package co.edu.local.xfit.dto;

import java.util.List;

import co.edu.local.xfit.model.Categoria;
import co.edu.local.xfit.model.Producto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SubcategoriaDTO {
	

    private Long id;

    private String nombre;

    private Categoria categoria;

    private List<Producto> products;
}
