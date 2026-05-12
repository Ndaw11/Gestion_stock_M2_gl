package sn.edu.isigroup.gl.gestionstock.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.edu.isigroup.gl.gestionstock.entity.Commande;

public interface CommandeRepository extends JpaRepository<Commande, Long> {

}