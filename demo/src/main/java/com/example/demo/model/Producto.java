package com.example.demo.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Table("producto")
public class Producto {

    @Id
    private Integer id;
    private String name;
    private Integer stock;
    @Column("sucursal_id")
    private Integer sucursalId;
}
