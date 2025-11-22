package co.edu.local.xfit.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.edu.local.xfit.model.Producto;
import co.edu.local.xfit.model.Subcategoria;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long>{

	public Producto findByNombre(String nombre);
	 boolean existsByNombreAndSubcategoria(String nombre, Subcategoria subcategoria);
}
