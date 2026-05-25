package session10_bai3.ptit_cntt1_it211_session10_bai3.config;


import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import session10_bai3.ptit_cntt1_it211_session10_bai3.model.Order;
import session10_bai3.ptit_cntt1_it211_session10_bai3.model.Promotion;
import session10_bai3.ptit_cntt1_it211_session10_bai3.repository.OrderRepository;
import session10_bai3.ptit_cntt1_it211_session10_bai3.repository.PromotionRepository;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final OrderRepository orderRepository;
    private final PromotionRepository promotionRepository;

    @Override
    public void run(String... args) {

        // ORDER
        Order order = Order.builder()
                .totalAmount(100000.0)
                .discountAmount(0.0)
                .finalAmount(100000.0)
                .build();

        orderRepository.save(order);

        // PROMOTION
        Promotion promotion = Promotion.builder()
                .code("SALE10")
                .discountPercent(10)
                .isActive(true)
                .build();

        promotionRepository.save(promotion);

        Promotion inactive = Promotion.builder()
                .code("LOCKED")
                .discountPercent(20)
                .isActive(false)
                .build();

        promotionRepository.save(inactive);
    }
}