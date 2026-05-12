package sn.edu.isigroup.gl.gestionstock.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.edu.isigroup.gl.gestionstock.entity.Employe;

public interface EmployeRepository extends JpaRepository<Employe, Integer> {

}