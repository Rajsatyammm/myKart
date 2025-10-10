package org.mykart.modules.seller.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.*;
import org.mykart.modules.seller.model.enums.UserType;

@Data
@RequiredArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class Seller {
    @Id
    @GeneratedValue
    private Long sellerId;
    private User user;

    @Builder.Default
    private final UserType userType = UserType.SELLER;
    private String storeName;
    private String description;
    private String gstNo;
}
