package com.app.basic.domain.entity;

import com.app.basic.domain.type.ProductStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.ColumnDefault;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor @AllArgsConstructor
@ToString
@Builder
@Entity
@Table(name="TBL_PRODUCT")
public class Product {

    @Id
    @GeneratedValue
    private Long id;

    @Column(unique = true, nullable = false)
    private String productName;

    private Integer ProductPrice;

    private String ProductBrand;
    private Date productReleaseDate;

    @Enumerated(EnumType.STRING)
    private ProductStatus productStatus;
}
