package sn.unchk.springboot.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import sn.unchk.springboot.entity.Order;
import sn.unchk.springboot.services.OrderService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/orders")
public class OrderController {

    private final OrderService orderService;

    // Ajouter une commande
    @PostMapping
    public Order createOrder(@RequestBody Order order) {
        return orderService.addOrder(order);
    }

    // Afficher toutes les commandes
    @GetMapping
    public List<Order> getAllOrders() {
        return orderService.listOrder();
    }
}
