package org.mykart.modules.seller.exceptions;

import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class NotFound extends RuntimeException {
    public NotFound() {
        super("not found");
    }
}
