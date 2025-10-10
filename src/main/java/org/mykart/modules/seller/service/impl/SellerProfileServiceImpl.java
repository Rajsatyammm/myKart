package org.mykart.modules.seller.service.impl;

import lombok.RequiredArgsConstructor;
import org.mykart.modules.seller.dto.request.SellerRegisterDto;
import org.mykart.modules.seller.exceptions.UserNotFound;
import org.mykart.modules.seller.model.Seller;
import org.mykart.modules.seller.model.User;
import org.mykart.modules.seller.repository.ISellerProfileRepo;
import org.mykart.modules.seller.repository.IUserRepo;
import org.mykart.modules.seller.service.ISellerProfileService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SellerProfileServiceImpl implements ISellerProfileService {

    private final ISellerProfileRepo sellerProfileRepo;
    private final IUserRepo userRepo;


    @Override
    public Seller registerSeller(SellerRegisterDto dto) {
        User existingUser = userRepo.findByEmail(dto.getEmail()).orElse(null);
        if (existingUser != null)
            throw new RuntimeException();
        User newUser = User.builder()
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .password(dto.getPassword())
                .phoneNumber(dto.getPhoneNumber())
                .addresses(dto.getAddresses())
                .build();
        Seller seller = Seller.builder()
                .user(newUser)
                .storeName(dto.getStoreName())
                .description(dto.getDescription())
                .gstNo(dto.getGstNo())
                .build();
        sellerProfileRepo.save(seller);
        return seller;
    }

    @Override
    public Seller deleteSeller(Long id) {
        Seller existingSeller = sellerProfileRepo.findByIdCustom(id).orElseThrow(UserNotFound::new);
        User user = existingSeller.getUser();
        return null;
    }
}
