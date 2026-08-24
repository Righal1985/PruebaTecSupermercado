package com.taskflow.pruebatecsupermercado.mapper;

import com.taskflow.pruebatecsupermercado.dto.DetalleVentaDTO;
import com.taskflow.pruebatecsupermercado.dto.ProductoDTO;
import com.taskflow.pruebatecsupermercado.dto.SucursalDTO;
import com.taskflow.pruebatecsupermercado.dto.VentaDTO;
import com.taskflow.pruebatecsupermercado.model.DetalleVenta;
import com.taskflow.pruebatecsupermercado.model.Producto;
import com.taskflow.pruebatecsupermercado.model.Sucursal;
import com.taskflow.pruebatecsupermercado.model.Venta;
import java.util.stream.Collectors;

public class Mapper {

    //Mapeo de producto  a ProductoDTO
    public static ProductoDTO toDTO(Producto p){
        if(p == null) return null;
        return ProductoDTO.builder()
                .id(p.getId())
                .nombre(p.getNombre())
                .categoria(p.getCategoria())
                .precio(p.getPrecio())
                .cantidad(p.getCantidad())
                .build();
    }

    //Mapeo de venta a   VentaDTO

    public static VentaDTO toDTO(Venta venta) {
        if (venta == null) return null;

        var detalle = venta.getDetalle().stream().map( det ->
                DetalleVentaDTO.builder()
                        .id(det.getProd().getId())
                        .nombreProd(det.getProd().getNombre())
                        .canProd(det.getCantProd())
                        .precio(det.getPrecio())
                        .subTotal(det.getPrecio() * det.getCantProd())
                        .build()
        ).collect(Collectors.toList());

        var total = detalle.stream()
                .map(DetalleVentaDTO::getSubTotal)
                .reduce(0.0, Double::sum);

        return VentaDTO.builder()
                .id(venta.getId())
                .fecha(venta.getFecha())
                .idSucursal(venta.getSucursal().getId())
                .estado(venta.getEstado())
                .detalle(detalle)
                .total(total)
                .build();
    }





    //Mapeo de sucursal  a SucursalDTO
    public static SucursalDTO toDTO(Sucursal s){
            if (s == null) return null;
            return SucursalDTO.builder()
                    .id(s.getId())
                    .nombre(s.getNombre())
                    .direccion(s.getDireccion())
                    .build();


    }}
