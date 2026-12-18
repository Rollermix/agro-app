package com.agro.app.price.purchasepoint;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "purchase_point_member")
@Getter
@NoArgsConstructor
public class PurchasePointMember {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "purchase_point_member_id")
    private Long purchasePointMemberId;
    @Column(name = "purchase_point_id", nullable = false)
    private Long purchasePointId;
    @Column(name = "user_id", nullable = false)
    private UUID userId;

    public PurchasePointMember(Long purchasePointId, UUID userId) {
        this.purchasePointId = purchasePointId;
        this.userId = userId;
    }
}

