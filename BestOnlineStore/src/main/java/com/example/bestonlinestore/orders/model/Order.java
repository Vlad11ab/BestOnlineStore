package com.example.bestonlinestore.orders.model;


import com.example.bestonlinestore.orderdetail.model.OrderDetail;
import com.example.bestonlinestore.users.model.User;
import com.fasterxml.jackson.annotation.JsonBackReference;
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
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @OneToMany(
            mappedBy = "order",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY
    )
    @JsonManagedReference
    Set<OrderDetail> orderdetails = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    @JsonBackReference
    private User user;

    @Column(name = "amount")
    @NotNull
    private Integer amount;

    @Column(name = "shipping_address")
    @NotBlank
    private String shippingAddress;


    public void addOrderDetails(OrderDetail orderDetail){
        this.orderdetails.add(orderDetail);
        orderDetail.setOrder(this);
    }

    public void removeOrderDetails(OrderDetail orderDetail){
        this.orderdetails.remove(orderDetail);
        orderDetail.setOrder(null);
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Order order = (Order) o;
        return id == order.id && amount == order.amount && Objects.equals(user, order.user) && Objects.equals(shippingAddress, order.shippingAddress);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, user, amount, shippingAddress);
    }

    @Override
    public String toString() {
        return "Order{" +
                "ammount=" + amount +
                ", id=" + id +
                ", user=" + user +
                ", shippingAddres='" + shippingAddress + '\'' + orderdetails+
                '}';
    }
}
