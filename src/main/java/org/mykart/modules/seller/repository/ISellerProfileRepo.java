package org.mykart.modules.seller.repository;

import org.mykart.modules.seller.model.Seller;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface ISellerProfileRepo extends JpaRepository<Seller, Long> {

    @Query()
    Optional<Seller> findByIdCustom(Long id);

    Optional<Seller> findByEmail(String email);
}
