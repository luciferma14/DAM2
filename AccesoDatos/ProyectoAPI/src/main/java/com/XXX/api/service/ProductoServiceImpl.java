package com.XXX.api.service;

import com.XXX.api.dto.*;
import com.XXX.api.model.Producto;
import com.XXX.api.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductoServiceImpl implements ProductoService {
    private final ProductoRepository repository;

    public ProductoServiceImpl(ProductoRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<ProductoDTO> obtenerTodos() {
        List<Producto> productos = repository.findAll();
        List<ProductoDTO> productosDTO = new ArrayList<>();
        for (Producto p : productos){
            productosDTO.add(convertirDTO(p));
        }
        return productosDTO;
    }

    @Override
    public ProductoDTO obtenerPorId(Long id) {
        Optional<Producto> p = repository.findById(id);
        if (p.isPresent())
            return convertirDTO(p.get());
        throw new RuntimeException("Producto no encontrado");
    }

    @Override
    public ProductoDTO crear(ProductoRequestDTO datos) {
        Producto producto = new Producto();
        producto.setNombre(datos.getNombre());
        producto.setDescripcion(datos.getDescripcion());
        producto.setPrecio(datos.getPrecio());
        Producto guardado = repository.save(producto);
        return convertirDTO(guardado);
    }

    @Override
    public ProductoDTO actualizar(Long id, ProductoRequestDTO datos) {
        Optional<Producto> p = repository.findById(id);
        if (p.isPresent()) {
            Producto prod = p.get();
            if (datos.getNombre() != null)
                prod.setNombre(datos.getNombre());
            if (datos.getPrecio() != null)
                prod.setPrecio(datos.getPrecio());
            if (datos.getDescripcion() != null)
                prod.setDescripcion(datos.getDescripcion());
            Producto actualizado = repository.save(prod);
            return convertirDTO(actualizado);
        }
        throw new RuntimeException("Producto no encontrado");
    }

    @Override
    public void eliminar(Long id) {
        if (!repository.existsById(id))
            throw new RuntimeException("Producto no encontrado");
        repository.deleteById(id);
    }

    private ProductoDTO convertirDTO(Producto p) {
        return new ProductoDTO(p.getId(), p.getNombre(), p.getDescripcion(), p.getPrecio());
    }
}