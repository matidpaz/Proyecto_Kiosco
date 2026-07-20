package com.techlab.ecommerce.DTOs.Response.Response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class VentaResponseDTO {
    private Integer idVenta;
    private LocalDateTime fechaVenta;
    private BigDecimal total = BigDecimal.ZERO;
    private String cliente;
    private Boolean pagoEfectivo;
    private Boolean pagoVirtual;
    private Boolean fiado;
}
