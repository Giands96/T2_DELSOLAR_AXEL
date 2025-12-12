package com.exament2.axeldelsolar.cibertec.services;

import com.exament2.axeldelsolar.cibertec.models.Proveedores;
import com.exament2.axeldelsolar.cibertec.repositories.ProveedoresRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProveedoresService {

    private ProveedoresRepository proveedoresRepository;

    public ProveedoresService(ProveedoresRepository proveedoresRepository) {
        this.proveedoresRepository = proveedoresRepository;
    }

    public List<Proveedores> listarTodos() {
        return proveedoresRepository.findAll();
    }

    public Proveedores obtenerProveedorConProductos(Long id) {
        return proveedoresRepository.findById(id)
                .orElse(null);
    }

    public Proveedores guardar(Proveedores proveedor) {
        return proveedoresRepository.save(proveedor);
    }

}
