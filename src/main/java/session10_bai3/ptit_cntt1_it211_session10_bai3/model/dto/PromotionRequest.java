package session10_bai3.ptit_cntt1_it211_session10_bai3.model.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PromotionRequest {

    @NotBlank(message = "Code không được để trống")
    private String code;

    @NotNull(message = "discountPercent không được để trống")
    @Min(value = 1, message = "discountPercent phải >= 1")
    @Max(value = 100, message = "discountPercent phải <= 100")
    private Integer discountPercent;

    @NotNull(message = "isActive không được để trống")
    private Boolean isActive;
}