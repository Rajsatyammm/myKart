package org.mykart.modules.seller.exceptions;

import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class UserAlreadyExists extends RuntimeException {
    private String message = "User already exists";

    public UserAlreadyExists() {
        super("user already exists");
    }

    public UserAlreadyExists(String message) {
        super(message);
        this.message = message;
    }
}
