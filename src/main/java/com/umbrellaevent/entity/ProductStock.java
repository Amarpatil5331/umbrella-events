package com.umbrellaevent.entity;

import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "product_stock")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ProductStock extends Audit {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Column(nullable = false)
    private String size;

    @Column(nullable = false)
    private String color;

    @Column(nullable = false, unique = true)
    private String barcode;

    @Column(nullable = false)
    private String productName;

    @Column(nullable = false)
    private String unit;

    @Column(nullable = false)
    private String hsnNo;

    @Column(nullable = false)
    private String productCode;

    @Column(nullable = false)
    private Double sellPrice;

    @Column(nullable = false)
    private String priceCode;

    @Column(nullable = false)
    private Integer receivedQuantity;

    @Column(nullable = false)
    private Integer missingQuantity;

    @Column(nullable = false)
    private Integer totalQuantity;

    @Column(nullable = false)
    private Integer stockQuantity;

    @Column(nullable = false)
    private Double pricePerUnit;

    @Column(nullable = true)
    private String imageUrl;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "material_id", nullable = false)
    private Material material;

    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "purchase_id", nullable = false)
    private Purchase purchase;
}
