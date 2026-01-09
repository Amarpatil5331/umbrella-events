package com.umbrellaevent.entity.dtos.purchase;

import com.umbrellaevent.entity.dtos.material.MaterialResponse;

import lombok.Data;

@Data
public class AvailableProductStockResponse {
    private String size;
    private String color;
    private String barcode;
    private String productName;
    private String unit;
    private String hsnNo;
    private String productCode;
    private Double sellPrice;
    private String priceCode;
    private Integer stockQuantity;
    private Double pricePerUnit;
    private String imageUrl;
    private MaterialResponse material;
}
