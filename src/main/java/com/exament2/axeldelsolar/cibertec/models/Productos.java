package com.exament2.axeldelsolar.cibertec.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="Productos")
public class Productos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private int id;
    @Column(name = "nombre_producto")
    private String nombreProducto;
    @Column(name="cantidad")
    private int cantidad;
    @Column(name="precio_unitario")
    private double precioUnitario;

    @ManyToOne
    @JoinColumn(name="id_proveedor", referencedColumnName = "id")
    private Proveedores proveedores;
}
