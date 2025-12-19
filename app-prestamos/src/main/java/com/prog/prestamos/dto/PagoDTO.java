package com.prog.prestamos.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
@ToString
public class PagoDTO {
    private Integer id;
    private Integer prestamoId;
    BigDecimal montoPago;
    Date fechaPago;

}
