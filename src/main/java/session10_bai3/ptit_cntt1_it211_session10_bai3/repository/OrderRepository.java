package session10_bai3.ptit_cntt1_it211_session10_bai3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import session10_bai3.ptit_cntt1_it211_session10_bai3.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}