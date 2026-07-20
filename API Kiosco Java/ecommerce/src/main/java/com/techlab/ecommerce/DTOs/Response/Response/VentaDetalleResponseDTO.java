package com.techlab.ecommerce.DTOs.Response.Response;

import java.util.ArrayList;
import java.util.List;

import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class VentaDetalleResponseDTO extends VentaResponseDTO {
    private List<DetalleVentaResponseDTO> lineas = new ArrayList<>();
}
