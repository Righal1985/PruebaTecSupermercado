package com.taskflow.pruebatecsupermercado.controller;
import com.taskflow.pruebatecsupermercado.dto.VentaDTO;
import com.taskflow.pruebatecsupermercado.service.IVentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/ventas")
public class VentaController {

    @Autowired
    private IVentaService ventaService;

    @GetMapping
    public ResponseEntity<List<VentaDTO>> traerVentas () {

        return ResponseEntity.ok(ventaService.traerVentas());
    }
    @PostMapping
    public ResponseEntity<VentaDTO> crearVenta (@RequestBody VentaDTO dto) {
        VentaDTO created = ventaService.crearVenta((dto));

        return ResponseEntity.created(URI.create("/api/ventas" + created.getId())).body(created);

    }

    @PutMapping ("/{id}")
    public VentaDTO actualizarVenta (@PathVariable Long id, @RequestBody VentaDTO dto) {
        return  ventaService.actualizarVenta(id, dto);

    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrarProducto (@PathVariable Long id) {
        ventaService.eliminarVenta(id);
        return  ResponseEntity.noContent().build();
    }
    @DeleteMapping("/detalle/{id}")
    public ResponseEntity<Void> eliminarDetalleVenta(@PathVariable Long id) {
        ventaService.eliminarDetalleVenta(id);
        return ResponseEntity.noContent().build();
    }
}
