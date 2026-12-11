package com.example.obfucation_demo.dtos;

import lombok.Data;

import java.time.LocalDate;

@Data
public class RequestOrderDTO {
    private String orderNumber;
    private Double orderQuantity;
    private String mainPlant;
    private String customerName;
    private String projectName;
    private String locationName;
    private LocalDate orderStartTime;
}
