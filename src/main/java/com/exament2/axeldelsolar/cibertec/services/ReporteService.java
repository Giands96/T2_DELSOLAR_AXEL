package com.exament2.axeldelsolar.cibertec.services;

import com.exament2.axeldelsolar.cibertec.dto.ProductoProveedorDTO;
import com.exament2.axeldelsolar.cibertec.models.Productos;
import com.exament2.axeldelsolar.cibertec.repositories.ProveedoresRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ReporteService {

    private final ProveedoresRepository proveedoresRepository;

    public ReporteService(ProveedoresRepository proveedoresRepository) {
        this.proveedoresRepository = proveedoresRepository;
    }

    public List<ProductoProveedorDTO> listarPorProveedorId(Long idProveedor) {

        if (idProveedor == null) {
            return List.of();
        }

        var proveedorOpt = proveedoresRepository.findById(idProveedor);

        if (proveedorOpt.isEmpty()) {
            return List.of();
        }

        var proveedor = proveedorOpt.get();
        List<ProductoProveedorDTO> resultado = new ArrayList<>();

        for (Productos prod : proveedor.getProductos()) {

            resultado.add(
                    new ProductoProveedorDTO(
                            prod.getNombreProducto(),
                            prod.getCantidad(),
                            prod.getPrecioUnitario(),
                            proveedor.getNombreProveedor(),
                            proveedor.getDireccion(),
                            proveedor.getApoderadoLegal()
                    )
            );
        }

        return resultado;
    }
}
