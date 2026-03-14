package org.example.ordermanagementsystem.db;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int userId;

    private String name;
    private String email;
    private String password;
    private String phone;
    private String role;

    @OneToMany(mappedBy = "user")
    private List<order> Orders;
}
