package com.ramzi.customororderservice.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;

@Entity
@Table(name = "items")
@Data
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long productId;      // Referenz zu einem Produkt (aus anderem Microservice)
    private String productName;  // Kopie für Anzeige
    private int quantity;
    private BigDecimal unitPrice;

    @ManyToOne(optional = false)
    @JoinColumn(name = "order_id")
    private Order order;




}
