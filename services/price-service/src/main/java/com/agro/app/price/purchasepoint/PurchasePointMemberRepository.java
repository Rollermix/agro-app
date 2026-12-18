package com.agro.app.price.purchasepoint;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PurchasePointMemberRepository extends JpaRepository<PurchasePointMember, Long> {
    boolean existsByPurchasePointIdAndUserId(Long purchasePointId, UUID userId);
}
