package com.prog.clientes.db;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Entity
@Table(name = "cliente")
@Getter
@Setter
@ToString(exclude = "inventory")
public class Cliente {
    @Id
    private Integer id;
    private String cedula;
    private String email;
//    @OneToOne(mappedBy = "cliente")
//    private Inventory inventory;

}
