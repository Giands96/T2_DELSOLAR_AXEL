package com.exament2.axeldelsolar.cibertec.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(name="Proveedores")
public class Proveedores {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private int id;

    @Column(name = "nombre_proveedor")
    private String nombreProveedor;

    @Column(name="direccion")
    private String direccion;

    @Column(name="apoderado_legal")
    private String apoderadoLegal;

    @JsonIgnore
    @OneToMany(mappedBy = "proveedores", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Productos> productos;


}
