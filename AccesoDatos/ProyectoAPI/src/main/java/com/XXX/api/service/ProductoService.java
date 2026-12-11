package com.XXX.api.service;

import com.XXX.api.dto.*;
import java.util.List;

public interface ProductoService {
 
    List<ProductoDTO> obtenerTodos();

    ProductoDTO obtenerPorId(Long id);

    ProductoDTO crear(ProductoRequestDTO datos);

    ProductoDTO actualizar(Long id, ProductoRequestDTO datos);

    void eliminar(Long id);
}