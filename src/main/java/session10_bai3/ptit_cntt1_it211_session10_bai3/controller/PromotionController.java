package session10_bai3.ptit_cntt1_it211_session10_bai3.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import session10_bai3.ptit_cntt1_it211_session10_bai3.model.Order;
import session10_bai3.ptit_cntt1_it211_session10_bai3.model.Promotion;
import session10_bai3.ptit_cntt1_it211_session10_bai3.model.dto.PromotionRequest;
import session10_bai3.ptit_cntt1_it211_session10_bai3.service.PromotionService;

@RestController
@RequestMapping("/api/promo")
@RequiredArgsConstructor
public class PromotionController {

    private final PromotionService promotionService;

    // POST /api/promo
    @PostMapping
    public Promotion createPromotion(
            @Valid @RequestBody PromotionRequest request
    ) {
        return promotionService.createPromotion(request);
    }

    // POST /api/promo/apply
    @PostMapping("/apply")
    public Order applyPromotion(
            @Valid @RequestBody ApplyPromotionRequest request
    ) {
        return promotionService.applyPromotion(
                request.getOrderId(),
                request.getPromoCode()
        );
    }
}