package sn.edu.isigroup.gl.gestionstock.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.edu.isigroup.gl.gestionstock.entity.ArticleCommande;

public interface ArticleCommandeRepository extends JpaRepository<ArticleCommande, Integer> {

}