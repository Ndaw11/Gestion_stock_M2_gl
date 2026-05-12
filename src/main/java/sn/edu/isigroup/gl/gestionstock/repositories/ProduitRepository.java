package sn.edu.isigroup.gl.gestionstock.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.edu.isigroup.gl.gestionstock.entity.Produit;

public interface ProduitRepository extends JpaRepository<Produit, Integer> {

}
