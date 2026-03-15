package com.example.demo.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Table("sucursal")
public class Sucursal {

    @Id
    private Integer id;
    private String name;
    @Column("franquicia_id")
    private Integer franquiciaId;
}
