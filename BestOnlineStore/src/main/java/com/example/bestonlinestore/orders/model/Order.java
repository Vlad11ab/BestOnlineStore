package com.example.bestonlinestore.orders.model;


import com.example.bestonlinestore.orderdetail.model.OrderDetail;
import com.example.bestonlinestore.users.model.User;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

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
    Set<OrderDetail> orderdetails = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "amount")
    @NotNull
    private int amount;

    @Column(name = "shipping_address")
    @NotBlank
    private String shippingAddres;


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
        return id == order.id && amount == order.amount && Objects.equals(user, order.user) && Objects.equals(shippingAddres, order.shippingAddres);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, user, amount, shippingAddres);
    }

    @Override
    public String toString() {
        return "Order{" +
                "ammount=" + amount +
                ", id=" + id +
                ", user=" + user +
                ", shippingAddres='" + shippingAddres + '\'' + orderdetails+
                '}';
    }
}
