package com.agro.app.price.purchasepoint.dto;

import com.agro.app.price.purchasepoint.PurchasePoint;
import com.agro.app.price.purchasepoint.Voivodeship;

import java.math.BigDecimal;
import java.time.Instant;

public record PurchasePointResponse(
        Long purchasePointId,
        String name,
        String city,
        String address,
        String postalCode,
        Voivodeship voivodeship,
        String county,
        BigDecimal latitude,
        BigDecimal longitude,
        String nip,
        String regon,
        String phoneNumber,
        String email,
        String website,
        boolean active,
        Instant createdAt,
        Instant updatedAt
) {

    public static PurchasePointResponse mapToResponse(PurchasePoint purchasePoint) {
        return new PurchasePointResponse(
                purchasePoint.getPurchasePointId(),
                purchasePoint.getName(),
                purchasePoint.getCity(),
                purchasePoint.getAddress(),
                purchasePoint.getPostalCode(),
                purchasePoint.getVoivodeship(),
                purchasePoint.getCounty(),
                purchasePoint.getLatitude(),
                purchasePoint.getLongitude(),
                purchasePoint.getNip(),
                purchasePoint.getRegon(),
                purchasePoint.getPhoneNumber(),
                purchasePoint.getEmail(),
                purchasePoint.getWebsite(),
                purchasePoint.isActive(),
                purchasePoint.getCreatedAt(),
                purchasePoint.getUpdatedAt()
        );
    }
}
