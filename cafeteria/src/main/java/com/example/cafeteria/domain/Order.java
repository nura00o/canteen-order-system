package com.example.cafeteria.domain;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.*;

@Entity @Table(name="orders")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Order {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional=false, fetch=FetchType.LAZY)
    private Customer customer;

    @ManyToMany
    @JoinTable(
            name="order_items",
            joinColumns=@JoinColumn(name="order_id"),
            inverseJoinColumns=@JoinColumn(name="menu_item_id")
    )
    private List<MenuItem> menuItems = new ArrayList<>();

    @Column(nullable=false, precision=12, scale=2)
    private BigDecimal totalPrice;

    @Column(nullable=false)
    private Instant createdAt;
}
