package session10_bai3.ptit_cntt1_it211_session10_bai3.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApplyPromotionRequest {

    @NotNull(message = "orderId không được để trống")
    private Long orderId;

    @NotBlank(message = "promoCode không được để trống")
    private String promoCode;
}