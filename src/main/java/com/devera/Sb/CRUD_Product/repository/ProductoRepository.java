package com.devera.Sb.CRUD_Product.repository;

import com.devera.Sb.CRUD_Product.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
