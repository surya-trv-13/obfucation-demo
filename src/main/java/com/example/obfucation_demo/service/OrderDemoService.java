package com.example.obfucation_demo.service;

import com.example.obfucation_demo.dtos.OrderDTO;
import com.example.obfucation_demo.dtos.RequestOrderDTO;
import org.springframework.stereotype.Service;

import java.util.List;

public interface OrderDemoService {
    public boolean createOrder(RequestOrderDTO requestOrderDTO);
    public OrderDTO getOrderById(Long id);
    public List<OrderDTO> getAllOrders();
}
