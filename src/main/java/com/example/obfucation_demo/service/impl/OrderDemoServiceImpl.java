package com.example.obfucation_demo.service.impl;

import com.example.obfucation_demo.dtos.OrderDTO;
import com.example.obfucation_demo.dtos.RequestOrderDTO;
import com.example.obfucation_demo.service.OrderDemoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
@Slf4j
public class OrderDemoServiceImpl implements OrderDemoService {

    private final AtomicLong sequence = new AtomicLong(0);
    private final Map<Long, OrderDTO> orders = new ConcurrentHashMap<>();

    @Override
    public boolean createOrder(RequestOrderDTO requestOrderDTO) {
        try {
            log.info("CREATE ORDER----------{}", requestOrderDTO.getOrderNumber());
            OrderDTO orderDTO = OrderDTO.toOrderDTO(requestOrderDTO);
            orderDTO.setId(sequence.incrementAndGet());

            orders.put(orderDTO.getId(), orderDTO);
            log.info("ORDER CREATION SUCCESSFUL -------- {}", orderDTO.getOrderNumber());
            return true;
        } catch (Exception ee) {
            log.error("Error occurred while creating order::", ee);
            return false;
        }
    }

    @Override
    public OrderDTO getOrderById(Long id) {
        OrderDTO orderDTO = orders.get(id);


        if(orderDTO == null) {
            return new OrderDTO();
        }
        return orderDTO;
    }

    @Override
    public List<OrderDTO> getAllOrders() {
        List<OrderDTO> orderDTOS = orders.values().stream().toList();
        log.info("Orders Fetched --- {}", orderDTOS.size());

        return orderDTOS;
    }
}
