package sn.edu.isigroup.gl.gestionstock.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.edu.isigroup.gl.gestionstock.entity.Client;

public interface ClientRepository extends JpaRepository<Client, Integer> {

}
