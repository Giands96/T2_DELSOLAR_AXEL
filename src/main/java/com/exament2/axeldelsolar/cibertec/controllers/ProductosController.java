package com.exament2.axeldelsolar.cibertec.controllers;


import com.exament2.axeldelsolar.cibertec.dto.ProductoProveedorDTO;
import com.exament2.axeldelsolar.cibertec.models.Productos;
import com.exament2.axeldelsolar.cibertec.services.ProductosService;
import com.exament2.axeldelsolar.cibertec.services.ReporteService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/productos")
public class ProductosController {

    private final ReporteService reporteService;
    private final ProductosService productosService;

    public ProductosController(ProductosService productosService, ReporteService reporteService) {
        this.productosService = productosService;
        this.reporteService = reporteService;
    }

    @GetMapping("/listar")
    public ResponseEntity<List<Productos>> listarPorductos() {
        List<Productos> productos = productosService.listarTodos();
        return ResponseEntity.ok(productos);
    }

    @GetMapping("/productos-por-proveedor/{idProveedor}")
    public ResponseEntity<List<ProductoProveedorDTO>> listarPorProveedor(
            @PathVariable Long idProveedor
    ) {
        var resultado = reporteService.listarPorProveedorId(idProveedor);
        return ResponseEntity.ok(resultado);
    }

    @PostMapping("/crear")
    public ResponseEntity<Productos> guardar(@RequestBody Productos producto) {
        Productos nuevoProducto = productosService.guardar(producto);
        return ResponseEntity.status(201).body(nuevoProducto);
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Long id) {
        productosService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

}
