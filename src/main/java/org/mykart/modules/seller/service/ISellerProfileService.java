package org.mykart.modules.seller.service;

import org.mykart.modules.seller.dto.request.SellerRegisterDto;
import org.mykart.modules.seller.model.Seller;

public interface ISellerProfileService {

    Seller registerSeller(SellerRegisterDto dto);
    Seller deleteSeller(Long id);
}
