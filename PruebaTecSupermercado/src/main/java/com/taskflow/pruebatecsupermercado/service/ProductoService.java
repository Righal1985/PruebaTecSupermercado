package com.taskflow.pruebatecsupermercado.service;

import com.taskflow.pruebatecsupermercado.dto.ProductoDTO;
import com.taskflow.pruebatecsupermercado.exception.NotFoundException;
import com.taskflow.pruebatecsupermercado.mapper.Mapper;
import com.taskflow.pruebatecsupermercado.model.Producto;
import com.taskflow.pruebatecsupermercado.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.rmi.NotBoundException;
import java.util.List;

@Service
public class ProductoService implements IProductoService{

    @Autowired
    private ProductoRepository repo;


    @Override
    public List<ProductoDTO> traerProductos() {
        return repo.findAll().stream().map(Mapper::toDTO).toList();

    }

    @Override
    public ProductoDTO crearProducto(ProductoDTO productoDto) {

        Producto prod = Producto.builder()
                .nombre(productoDto.getNombre())
                .categoria(productoDto.getCategoria())
                .precio(productoDto.getPrecio())
                .cantidad(productoDto.getCantidad())
                .build();

        return Mapper.toDTO((repo.save(prod)));


    }

    @Override
    public ProductoDTO actualizarProducto(Long id, ProductoDTO productoDto) {

        Producto prod = repo.findById(id)
        .orElseThrow(() -> new NotFoundException("Producto No Encontrado"));

        prod.setNombre(productoDto.getNombre());
        prod.setCategoria(productoDto.getCategoria());
        prod.setCantidad(productoDto.getCantidad());
        prod.setPrecio(productoDto.getPrecio());

        return Mapper.toDTO(repo.save(prod));
    }

    @Override
    public void eliminarProducto(Long id) {
        if(!repo.existsById(id)){
            throw  new NotFoundException("Producto No Encontrado para Eliminar");
        }
        repo.deleteById(id);

    }
}
