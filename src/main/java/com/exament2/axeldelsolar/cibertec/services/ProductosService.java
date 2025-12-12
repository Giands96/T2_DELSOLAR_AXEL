package com.exament2.axeldelsolar.cibertec.services;

import com.exament2.axeldelsolar.cibertec.models.Productos;
import com.exament2.axeldelsolar.cibertec.repositories.ProductosRepository;
import com.exament2.axeldelsolar.cibertec.repositories.ProveedoresRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductosService  {

    private final ProductosRepository productosRepository;
    private final ProveedoresRepository proveedoresRepository;

    public ProductosService(ProductosRepository productosRepository, ProveedoresRepository proveedoresRepository) {
        this.productosRepository = productosRepository;
        this.proveedoresRepository = proveedoresRepository;
    }

    public List<Productos> listarTodos() {
        return productosRepository.findAll();
    }

    public void eliminar(Long id) {
        productosRepository.deleteById(id);
    }

    public List<Productos> listarPorProveedor(Long proveedorId) {
        return productosRepository.findByProveedores_Id(proveedorId);
    }

    public Productos guardar(Productos producto) {
        if (producto.getProveedores() != null && producto.getProveedores().getId() != 0) {
            var proveedor = proveedoresRepository.findById(
                    (long) producto.getProveedores().getId()
            ).orElseThrow(() -> new RuntimeException("Proveedor no encontrado"));

            producto.setProveedores(proveedor);
        } else {
            throw new RuntimeException("El producto debe tener un proveedor válido");
        }
        return productosRepository.save(producto);
    }

}
