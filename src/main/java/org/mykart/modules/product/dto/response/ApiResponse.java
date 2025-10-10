package org.mykart.modules.product.dto.response;

import lombok.Builder;
import lombok.Data;
import org.springframework.http.HttpStatus;

@Data
@Builder
public class ApiResponse {
    private Object data;
    private boolean success;
    private HttpStatus status;
    private String message;
}
