package com.umbrellaevent.entity.dtos.purchase;

import java.util.UUID;

import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductStockRequest {
    private UUID id;
    private String tempId; // for new stocks
    private String size;
    private String color;
    private String barcode;
    private String productName;
    private String unit;
    private String hsnNo;
    private Integer receivedQuantity;
    private Integer missingQuantity;
    private Integer totalQuantity;
    private Double pricePerUnit;
    private String productCode;
    private Double sellPrice;
    private String priceCode;
    private UUID materialId;
    private String materialName;

    @JsonIgnore
    private MultipartFile image;
}
