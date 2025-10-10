package org.mykart.modules.seller.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Data;
import org.mykart.modules.seller.model.Address;

import java.util.List;

@Data
@Builder
public class SellerRegisterDto {

    @Size(min = 3)
    @NotBlank
    private String firstName;
    private String lastName;
    private String email;
    @NotBlank
    private String password;

    @Size(min = 10, max = 10)
    private Long phoneNumber;

    @NotBlank
    private String storeName;

    private String description;
    private String gstNo;

    private List<Address> addresses;
}
