package com.example.obfucation_demo.controllers;

import com.example.obfucation_demo.dtos.OrderDTO;
import com.example.obfucation_demo.dtos.RequestOrderDTO;
import com.example.obfucation_demo.service.OrderDemoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class DemoController {

    private final OrderDemoService orderDemoService;

    @GetMapping("/all-orders")
    public ResponseEntity<List<OrderDTO>> getOrders() {
        List<OrderDTO> orderDTOList = orderDemoService.getAllOrders();
        return ResponseEntity.ok(orderDTOList);
    }

    @PostMapping
    public ResponseEntity<Boolean> createOrder(@RequestBody RequestOrderDTO orders) {
        boolean createOrder = orderDemoService.createOrder(orders);
        return ResponseEntity.ok(createOrder);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderDTO> getOrderById(@PathVariable("id") Long id) {
        OrderDTO orderDTO = orderDemoService.getOrderById(id);
        return ResponseEntity.ok(orderDTO);
    }
}
