package com.taskflow.pruebatecsupermercado.service;

import com.taskflow.pruebatecsupermercado.dto.DetalleVentaDTO;
import com.taskflow.pruebatecsupermercado.dto.VentaDTO;
import com.taskflow.pruebatecsupermercado.exception.NotFoundException;
import com.taskflow.pruebatecsupermercado.mapper.Mapper;
import com.taskflow.pruebatecsupermercado.model.DetalleVenta;
import com.taskflow.pruebatecsupermercado.model.Producto;
import com.taskflow.pruebatecsupermercado.model.Sucursal;
import com.taskflow.pruebatecsupermercado.model.Venta;
import com.taskflow.pruebatecsupermercado.repository.DetalleVentaRepository;
import com.taskflow.pruebatecsupermercado.repository.ProductoRepository;
import com.taskflow.pruebatecsupermercado.repository.SucursalRepository;
import com.taskflow.pruebatecsupermercado.repository.VentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class VentaService implements IVentaService {

    @Autowired
    private VentaRepository ventaRepo;
    @Autowired
    private ProductoRepository productoRepo;
    @Autowired
    private SucursalRepository sucursalRepo;


    @Override
    public List<VentaDTO> traerVentas() {
        List<Venta> ventas = ventaRepo.findAll();
        List<VentaDTO> ventasDto = new ArrayList<>();
        VentaDTO dto;
        for (Venta v : ventas) {
             dto = Mapper.toDTO(v);
            ventasDto.add (dto);
        }

        return ventasDto;
    }

    @Override
    public VentaDTO crearVenta(VentaDTO ventaDto) {
        if(ventaDto == null) throw new RuntimeException("ventaDTO es null");
        if(ventaDto.getIdSucursal() ==null) throw new RuntimeException("Debe indicar la sucursal");
        if(ventaDto.getDetalle() == null || ventaDto.getDetalle().isEmpty())
            throw new RuntimeException("Debe incluir al menos un producto");

        //Buscar la sucursal
        Sucursal suc = sucursalRepo.findById(ventaDto.getIdSucursal()).orElse(null);
        if(suc == null){
            throw  new NotFoundException("Sucursal no encontrada");
        }

        //Crear la venta
        Venta vent = new Venta();
        vent.setFecha(ventaDto.getFecha());
        vent.setEstado(ventaDto.getEstado());
        vent.setSucursal(suc);
        vent.setTotal(ventaDto.getTotal());

        //La lista de detalles
        // --> aca estan los productos
        List<DetalleVenta> detalles = new ArrayList<>();
        Double totalCalculado = 0.0;

        for(DetalleVentaDTO detDTO : ventaDto.getDetalle()){
            Producto p = productoRepo.findByNombre(detDTO.getNombreProd()).orElse(null);
            if(p == null) {
                throw new RuntimeException("Producto no encontrado: " + detDTO.getNombreProd());
            }

            DetalleVenta detalleVent = new DetalleVenta();
            detalleVent.setVenta(vent); // <- Muy importante para mantener la relación bidireccional
            detalleVent.setProd(p);
            detalleVent.setPrecio(detDTO.getPrecio());
            detalleVent.setCantProd(detDTO.getCanProd());

            detalles.add(detalleVent);
            totalCalculado = totalCalculado+(detDTO.getPrecio()*detDTO.getCanProd());

        }
        //seteamos lista de detalle Venta
        vent.setDetalle(detalles);

        //guardamos enla BD
        ventaRepo.save(vent);

        //Mapeo de salida
        VentaDTO ventaSalida = Mapper.toDTO(vent);

        return ventaSalida;



    }

    @Override
    public VentaDTO actualizarVenta(Long id, VentaDTO ventaDto) {
        //Busacar si la venta existe para actualizarla

        Venta v = ventaRepo.findById(id).orElse(null);
        if (v == null) throw new RuntimeException(("Venta no encontrada"));

        if(ventaDto.getFecha()!=null) {
            v.setFecha((ventaDto.getFecha()));
        }
        if(ventaDto.getEstado()!=null) {
            v.setEstado(ventaDto.getEstado());
        }
        if(ventaDto.getTotal()!=null) {
            v.setTotal(ventaDto.getTotal());
        }
        if(ventaDto.getIdSucursal()!=null) {
            Sucursal suc = sucursalRepo.findById(ventaDto.getIdSucursal()).orElse(null);
            if(suc == null) throw  new NotFoundException("Sucursal no encontrada");
            v.setSucursal(suc);
        }
        ventaRepo.save(v);
        VentaDTO ventaSalida = Mapper.toDTO(v);

        return ventaSalida;
    }

    @Override
    public void eliminarVenta(Long id) {
        Venta v = ventaRepo.findById(id).orElse(null);
        if (v == null) throw new RuntimeException(("Venta no encontrada"));
        ventaRepo.delete(v);


    }
    @Autowired
    private DetalleVentaRepository detalleVentaRepo;

    public void eliminarDetalleVenta(Long idDetalle) {
        DetalleVenta detalle = detalleVentaRepo.findById(idDetalle)
                .orElseThrow(() -> new RuntimeException("Detalle de venta no encontrado"));
        detalleVentaRepo.delete(detalle);
    }
}
