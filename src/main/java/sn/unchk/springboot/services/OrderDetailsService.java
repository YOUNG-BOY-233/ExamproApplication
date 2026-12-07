package sn.unchk.springboot.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.unchk.springboot.entity.OrderDetails;
import sn.unchk.springboot.repository.OrderDetailsRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderDetailsService {

    private final OrderDetailsRepository orderDetailsRepository;

    public OrderDetails addOrderDetails(OrderDetails details) {
        return orderDetailsRepository.save(details);
    }

    public List<OrderDetails> listOrderDetails() {
        return orderDetailsRepository.findAll();
    }

    public OrderDetails getOrderDetails(Long id) {
        return orderDetailsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Détail de commande introuvable"));
    }

    public void deleteOrderDetails(Long id) {
        orderDetailsRepository.deleteById(id);
    }
}
