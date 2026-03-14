package org.example.ordermanagementsystem.db;

import jakarta.persistence.*;

@Entity
public class orderitem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderitemid;
    private Integer quantity;
    private Double price;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private order Order;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private product Product;
}
