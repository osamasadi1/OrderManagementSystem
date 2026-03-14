package org.example.ordermanagementsystem.db;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderid;

    private String orderstatus;
    private LocalDateTime orderTime;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;


    @ManyToOne
    @JoinColumn(name = "restaurant_id")
    private User restaurant;

    @ManyToOne
    @JoinColumn(name = "delivery_id")
    private User delivery;


}
