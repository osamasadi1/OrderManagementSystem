package org.example.ordermanagementsystem.db;


import jakarta.persistence.*;

@Entity
public class product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long prodectid;

    private String prodectname;
    private String prodectprice;
    private String prodectquantity;
    private String prodectdescription;
}
