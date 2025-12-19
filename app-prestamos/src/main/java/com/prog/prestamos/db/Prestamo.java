package com.prog.prestamos.db;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "prestamos")
@Getter @Setter
public class Prestamo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Integer id;

    @Column(name="monto_total")
    BigDecimal montoTotal;
    @Column(name="tasa_interes")
    BigDecimal tasaInteres;
    @Column(name="cliente_id")
    private Integer clienteId;
}
