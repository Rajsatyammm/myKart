package org.mykart.modules.seller.model;

import jakarta.persistence.Entity;
import lombok.Builder;
import org.mykart.modules.seller.model.base.BaseClass;
import org.mykart.modules.seller.model.enums.AccountStatus;
import org.mykart.modules.seller.model.enums.DataStatus;
import org.mykart.modules.seller.model.enums.Role;

import java.util.List;

@Entity
@Builder
public class User extends BaseClass {
    private String firstName;
    private String lastName;
    private String password;
    private Long phoneNumber;

    private List<Address> addresses;

    @Builder.Default
    private Role role = Role.USER;

    @Builder.Default
    private DataStatus dataStatus = DataStatus.ACTIVE;

    @Builder.Default
    private AccountStatus accountStatus = AccountStatus.ACTIVE;
}
