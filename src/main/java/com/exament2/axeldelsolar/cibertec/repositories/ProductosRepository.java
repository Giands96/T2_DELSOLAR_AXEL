package com.exament2.axeldelsolar.cibertec.repositories;

import com.exament2.axeldelsolar.cibertec.models.Productos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductosRepository extends JpaRepository<Productos,Long> {
    List<Productos> findByProveedores_Id(Long id);
}
