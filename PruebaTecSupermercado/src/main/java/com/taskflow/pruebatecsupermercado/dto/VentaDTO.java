package com.taskflow.pruebatecsupermercado.dto;

import com.taskflow.pruebatecsupermercado.model.DetalleVenta;
import com.taskflow.pruebatecsupermercado.model.Sucursal;
import jakarta.persistence.ManyToOne;
import lombok.*;

import java.time.LocalDate;
import java.util.List;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VentaDTO {
    //datos de la venta
    private Long id;
    private LocalDate fecha;
    private String estado;

    //dato de la sucursal
    private Long idSucursal;
    //lista de detalles
    private List<DetalleVentaDTO>detalle;
    //total de la venta
    private  Double total;
}
