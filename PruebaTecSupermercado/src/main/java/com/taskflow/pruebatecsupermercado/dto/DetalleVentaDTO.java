package com.taskflow.pruebatecsupermercado.dto;

import com.taskflow.pruebatecsupermercado.model.Producto;
import com.taskflow.pruebatecsupermercado.model.Venta;
import jakarta.persistence.ManyToOne;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DetalleVentaDTO {
    private Long id;
    private String nombreProd;
    private Integer canProd;

    private Double precio;
    private Double subTotal;
}
