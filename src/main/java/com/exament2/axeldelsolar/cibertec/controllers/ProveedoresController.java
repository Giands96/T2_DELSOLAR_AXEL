package com.exament2.axeldelsolar.cibertec.controllers;

import com.exament2.axeldelsolar.cibertec.models.Proveedores;
import com.exament2.axeldelsolar.cibertec.services.ProveedoresService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/proveedores")
@RestController
public class ProveedoresController {

    private final ProveedoresService proveedoresService;

    public ProveedoresController(ProveedoresService proveedoresService) {
        this.proveedoresService = proveedoresService;
    }

    @GetMapping("/listar")
    public ResponseEntity<List<Proveedores>> listarTodos() {
        List<Proveedores> proveedores = proveedoresService.listarTodos();
        return ResponseEntity.ok(proveedores);
    }

    @PostMapping("/crear")
    public ResponseEntity<Proveedores> guardar(@RequestBody Proveedores proveedor) {
        Proveedores nuevoProveedor = proveedoresService.guardar(proveedor);
        return ResponseEntity.status(201).body(nuevoProveedor);
    }
}
