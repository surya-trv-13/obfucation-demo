package com.example.obfucation_demo.dtos;

import lombok.Data;

import java.time.LocalDate;

@Data
public class OrderDTO {
    private Long id;
    private String orderNumber;
    private Double orderQuantity;
    private String mainPlant;
    private String customerName;
    private String projectName;
    private String locationName;
    private LocalDate orderStartTime;

    public static OrderDTO toOrderDTO(RequestOrderDTO requestOrderDTO) {
        OrderDTO orderDTO = new OrderDTO();
        orderDTO.setOrderNumber(requestOrderDTO.getOrderNumber());
        orderDTO.setOrderQuantity(requestOrderDTO.getOrderQuantity());
        orderDTO.setMainPlant(requestOrderDTO.getMainPlant());
        orderDTO.setCustomerName(requestOrderDTO.getCustomerName());
        orderDTO.setProjectName(requestOrderDTO.getProjectName());
        orderDTO.setLocationName(requestOrderDTO.getLocationName());
        orderDTO.setOrderStartTime(requestOrderDTO.getOrderStartTime());

        return orderDTO;
    }
}
