package co.edu.local.xfit.dto;

import java.util.List;

import co.edu.local.xfit.model.Subcategoria;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoriaDTO {

	private Long id;

    private String nombre;

    private List<Subcategoria> subcategorias;
	
}
