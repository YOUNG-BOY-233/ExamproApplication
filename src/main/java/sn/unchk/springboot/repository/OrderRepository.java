package sn.unchk.springboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.unchk.springboot.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
