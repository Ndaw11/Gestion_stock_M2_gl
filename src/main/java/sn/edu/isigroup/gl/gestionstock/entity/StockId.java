package sn.edu.isigroup.gl.gestionstock.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@EqualsAndHashCode
@Table(name = "stock_id")
public class StockId implements Serializable {

    private Integer magasinId;
    private Integer produitId;
}