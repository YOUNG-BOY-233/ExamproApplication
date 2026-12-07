package sn.unchk.springboot.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import sn.unchk.springboot.entity.OrderDetails;
import sn.unchk.springboot.services.OrderDetailsService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/order-details")
public class OrderDetailsController {

    private final OrderDetailsService orderDetailsService;

    // Ajouter un détail de commande
    @PostMapping
    public OrderDetails createOrderDetails(
            @RequestBody OrderDetails orderDetails) {
        return orderDetailsService.addOrderDetails(orderDetails);
    }

    // Afficher tous les détails de commande
    @GetMapping
    public List<OrderDetails> getAllOrderDetails() {
        return orderDetailsService.listOrderDetails();
    }
}
