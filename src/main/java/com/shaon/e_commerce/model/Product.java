package com.shaon.e_commerce.model;


import jakarta.persistence.Cacheable;
import jakarta.persistence.Entity;
import lombok.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE, region = "productCache")
public class Product extends BaseEntity{


    private String productName;
    private String productDescription;
    private Double productPrice;
}
