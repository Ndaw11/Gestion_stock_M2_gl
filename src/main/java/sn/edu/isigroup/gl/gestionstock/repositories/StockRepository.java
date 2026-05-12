package sn.edu.isigroup.gl.gestionstock.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.edu.isigroup.gl.gestionstock.entity.Stock;
import sn.edu.isigroup.gl.gestionstock.entity.StockId;

public interface StockRepository extends JpaRepository<Stock, StockId> {

}