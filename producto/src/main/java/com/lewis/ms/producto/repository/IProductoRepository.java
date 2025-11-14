package com.lewis.ms.producto.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.lewis.ms.producto.model.ProductoModel;

@Repository
public interface IProductoRepository extends CrudRepository<ProductoModel,Long> {

}



