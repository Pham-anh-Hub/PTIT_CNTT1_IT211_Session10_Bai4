package session10_bai3.ptit_cntt1_it211_session10_bai3.service;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import session10_bai3.ptit_cntt1_it211_session10_bai3.exceptions.BusinessException;
import session10_bai3.ptit_cntt1_it211_session10_bai3.model.Order;
import session10_bai3.ptit_cntt1_it211_session10_bai3.model.Promotion;
import session10_bai3.ptit_cntt1_it211_session10_bai3.model.dto.PromotionRequest;
import session10_bai3.ptit_cntt1_it211_session10_bai3.repository.OrderRepository;
import session10_bai3.ptit_cntt1_it211_session10_bai3.repository.PromotionRepository;

@Service
@RequiredArgsConstructor
@Slf4j
public class PromotionService {

    private final PromotionRepository promotionRepository;
    private final OrderRepository orderRepository;

    // Tạo promotion
    public Promotion createPromotion(PromotionRequest request) {

        Promotion promotion = Promotion.builder()
                .code(request.getCode())
                .discountPercent(request.getDiscountPercent())
                .isActive(request.getIsActive())
                .build();

        log.debug("Creating promotion: {}", request.getCode());

        return promotionRepository.save(promotion);
    }

    // Apply promotion
    public Order applyPromotion(Long orderId, String promoCode) {

        log.debug("Applying promoCode {} for order {}", promoCode, orderId);

        // CASE TEST 500
        if ("CRASH".equalsIgnoreCase(promoCode)) {
            throw new NullPointerException("Simulated crash");
        }

        // CASE TEST 400
        if ("EXPIRED".equalsIgnoreCase(promoCode)) {
            throw new BusinessException("PROMO_INVALID", "Mã giảm giá đã hết hạn");
        }

        Order order = orderRepository.findById(orderId).orElseThrow(() ->
                        new BusinessException("ORDER_NOT_FOUND", "Không tìm thấy đơn hàng")
                );

        Promotion promotion = promotionRepository.findByCode(promoCode)
                .orElseThrow(() ->
                        new BusinessException("PROMO_INVALID", "Mã giảm giá không tồn tại")
                );

        if (!promotion.getIsActive()) {
            throw new BusinessException("PROMO_INVALID", "Mã giảm giá đã bị vô hiệu hóa");
        }

        double discountAmount = order.getTotalAmount() * promotion.getDiscountPercent() / 100.0;

        double finalAmount = order.getTotalAmount() - discountAmount;

        order.setDiscountAmount(discountAmount);
        order.setFinalAmount(finalAmount);

        log.debug("Discount applied successfully. Final amount = {}", finalAmount);
        return orderRepository.save(order);
    }
}