package com.lewis.ms.producto.service;

import java.util.List;

import com.lewis.ms.producto.dto.ProductoRequestUpdate;
import com.lewis.ms.producto.model.ProductoModel;

public interface IProductoService {

    public ProductoModel add(ProductoModel invoice);

    public List<ProductoModel> findAll();

    public ProductoModel findById(Long idProducto);

    public ProductoModel update(Long idProducto, ProductoRequestUpdate productoModel);

    public void deleteById(Long id);

}



