package com.taskflow.pruebatecsupermercado.service;

import com.taskflow.pruebatecsupermercado.dto.VentaDTO;

import java.util.List;

public interface IVentaService {

    List<VentaDTO> traerVentas();
    VentaDTO crearVenta(VentaDTO ventaDto);
    VentaDTO actualizarVenta(Long id, VentaDTO ventaDto);

    void eliminarVenta(Long id);
    void eliminarDetalleVenta(Long id);
}
