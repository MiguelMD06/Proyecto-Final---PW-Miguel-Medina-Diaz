package co.edu.local.xfit.dto;

import java.time.LocalDateTime;
import java.util.List;

import co.edu.local.xfit.model.PedidoDetalles;
import co.edu.local.xfit.model.PedidoEstado;
import co.edu.local.xfit.model.Usuario;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class PedidoDTO {

	private Long id;

	private Usuario usuario;

    private PedidoEstado estado;

    private double total;

    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaActualizacion;

    public void prePersist() {
        fechaCreacion = LocalDateTime.now();
        fechaActualizacion = LocalDateTime.now();
    }

    public void preUpdate() {
        fechaActualizacion = LocalDateTime.now();
    }

    private List<PedidoDetalles> items;
    
    
}
