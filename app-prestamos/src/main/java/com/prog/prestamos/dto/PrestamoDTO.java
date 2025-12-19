package com.prog.prestamos.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@ToString
public class PrestamoDTO {
    private Integer id;
    private Integer clienteId;
    BigDecimal montoTotal;
    BigDecimal tasaInteres;

    List<PagoDTO> pagos;

}
