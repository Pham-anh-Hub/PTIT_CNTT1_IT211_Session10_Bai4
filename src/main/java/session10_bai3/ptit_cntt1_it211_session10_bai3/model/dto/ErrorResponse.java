package session10_bai3.ptit_cntt1_it211_session10_bai3.model.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ErrorResponse {

    private int status;

    private String errorCode;

    private String message;
}