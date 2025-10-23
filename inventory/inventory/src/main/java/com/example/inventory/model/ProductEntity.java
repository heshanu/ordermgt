package com.example.inventory.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity()
@Data
@AllArgsConstructor
@Builder
@NoArgsConstructor
@Table(name = "product")
public class ProductEntity {
    @Id
    private String id;
    private String name;
    private String description;
    private String skuCode;
    private BigDecimal price;



}