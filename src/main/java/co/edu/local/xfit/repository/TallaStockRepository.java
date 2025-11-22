package co.edu.local.xfit.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.edu.local.xfit.model.TallaStock;

@Repository
public interface TallaStockRepository extends JpaRepository<TallaStock, Long>{

	
}
