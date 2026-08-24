package com.taskflow.pruebatecsupermercado.controller;
import com.taskflow.pruebatecsupermercado.dto.SucursalDTO;
import com.taskflow.pruebatecsupermercado.service.ISucursalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/sucursales")
public class SucursalController {

    @Autowired
    private ISucursalService sucursalService;

    @GetMapping
    public ResponseEntity<List<SucursalDTO>> traerSucursal () {

        return ResponseEntity.ok(sucursalService.traerSucursales());
    }
    @PostMapping
    public ResponseEntity<SucursalDTO> crearSucursal(@RequestBody SucursalDTO dto) {
        SucursalDTO created = sucursalService.crearSucursal((dto));

        return ResponseEntity.created(URI.create("/api/sucursales" + created.getId())).body(created);

    }

    @PutMapping ("/{id}")
    public ResponseEntity<SucursalDTO> actualizarSucursal(@PathVariable Long id, @RequestBody SucursalDTO dto) {
        return  ResponseEntity.ok(sucursalService.actualizarSucursal(id, dto));

    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrarProducto (@PathVariable Long id) {
        sucursalService.eliminarSucursal(id);
        return  ResponseEntity.noContent().build();
    }

}
