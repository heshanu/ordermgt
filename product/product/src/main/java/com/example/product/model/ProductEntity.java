package com.example.product.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.util.UUID;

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