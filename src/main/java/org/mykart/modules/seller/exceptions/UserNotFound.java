package org.mykart.modules.seller.exceptions;

import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class UserNotFound extends RuntimeException {
    private String message = "User not found";

    public UserNotFound() {
        super("user not found");
    }

    public UserNotFound(String message) {
        super(message);
        this.message = message;
    }
}
