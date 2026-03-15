package com.example.demo.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Table("franquicia")
public class Franquicia {

    @Id
    private Integer id;
    private String name;
}
