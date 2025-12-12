package com.exament2.axeldelsolar.cibertec.repositories;

import com.exament2.axeldelsolar.cibertec.models.Proveedores;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProveedoresRepository extends JpaRepository<Proveedores,Long> {

    List<Proveedores> findByNombreProveedorContainingIgnoreCase(String nombreProveedor);
    List<Proveedores> findByDireccionContainingIgnoreCase(String direccion);
    List<Proveedores> findByApoderadoLegalContainingIgnoreCase(String apoderadoLegal);
}
