package com.agro.app.price.product;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.Hibernate;

import java.util.Objects;

@Entity
@Table(name = "product",
        uniqueConstraints = @UniqueConstraint(name = Product.UQ_PRODUCT_NAME, columnNames = "product_name"))
@Getter
@NoArgsConstructor
public class Product {

    public static final String UQ_PRODUCT_NAME = "uq_product_name";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    private Long productId;

    @Column(name = "product_name", nullable = false)
    private String productName;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        Product product = (Product) o;
        return Objects.equals(getProductName(), product.getProductName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(productName);
    }

    public Product(String productName) {
        this.productName = productName;
    }
}
