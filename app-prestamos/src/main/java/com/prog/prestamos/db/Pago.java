package com.prog.prestamos.db;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;

@Entity
@Table(name = "pago")
@Getter @Setter
public class Pago {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Integer id;
    @Column(name="prestamo_id")
    private Integer prestamoId;
    @Column(name="monto_pago")
    BigDecimal montoPago;
    @Column(name="fecha_pago")
    Date fechaPago;

}
