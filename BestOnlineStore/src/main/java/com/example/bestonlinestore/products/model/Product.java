package com.example.bestonlinestore.products.model;

import com.example.bestonlinestore.orderdetail.model.OrderDetail;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.springframework.jmx.export.annotation.ManagedResource;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @OneToMany(
            mappedBy = "product",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY
    )
    @JsonManagedReference
    Set<OrderDetail> orderdetails = new HashSet<>();

    @Column(name = "product_name")
    @NotBlank
    private String name;

    @Column(name = "price")
    @NotNull
    private Integer price;

    @Column(name = "weight")
    @NotNull
    private Integer weight;

    @Column(name = "category")
    @NotBlank
    private String category;

    @Column(name = "stock")
    @NotNull
    private Integer stock;

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", weight=" + weight +
                ", category='" + category + '\'' +
                ", stock=" + stock +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return id == product.id && price == product.price && weight == product.weight && stock == product.stock && Objects.equals(name, product.name) && Objects.equals(category, product.category);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, price, weight, category, stock);
    }
}
