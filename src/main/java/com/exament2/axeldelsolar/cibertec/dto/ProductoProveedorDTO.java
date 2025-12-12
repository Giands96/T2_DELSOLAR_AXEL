package com.exament2.axeldelsolar.cibertec.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ProductoProveedorDTO {
    private String nombreProducto;
    private int cantidad;
    private double precioUnitario;

    private String nombreProveedor;
    private String direccion;
    private String apoderadoLegal;
}
