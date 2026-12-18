package com.agro.app.price.purchasepoint;

import com.agro.app.price.purchasepoint.dto.PurchasePointRequest;
import com.agro.app.price.purchasepoint.dto.PurchasePointResponse;
import com.agro.app.price.purchasepoint.exception.NotPurchasePointMemberException;
import com.agro.app.price.purchasepoint.exception.PurchasePointNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PurchasePointService {

    private final PurchasePointRepository purchasePointRepository;
    private final PurchasePointMemberRepository purchasePointMemberRepository;

    @Transactional(readOnly = true)
    public List<PurchasePointResponse> getPurchasePoints() {
        return purchasePointRepository.findAll().stream()
                .map(PurchasePointResponse::mapToResponse)
                .toList();
    }

    @Transactional
    public PurchasePointResponse createPurchasePoint(PurchasePointRequest purchasePointRequest, UUID userId) {
        PurchasePoint saved = purchasePointRepository.save(purchasePointRequest.toPurchasePoint());
        purchasePointMemberRepository.save(new PurchasePointMember(saved.getPurchasePointId(), userId));
        return PurchasePointResponse.mapToResponse(saved);
    }

    @Transactional(readOnly = true)
    public PurchasePointResponse getPurchasePoint(Long purchasePointId) {
        return purchasePointRepository.findById(purchasePointId)
                .map(PurchasePointResponse::mapToResponse)
                .orElseThrow(() -> new PurchasePointNotFoundException(purchasePointId));
    }

    public PurchasePoint findById(Long purchasePointId) {
       return purchasePointRepository.findById(purchasePointId)
               .orElseThrow(() -> new PurchasePointNotFoundException(purchasePointId));
    }

    public void requireMember(Long purchasePointId, UUID userId) {
        if (!purchasePointMemberRepository.existsByPurchasePointIdAndUserId(purchasePointId, userId)) {
            throw new NotPurchasePointMemberException(purchasePointId);
        }
    }
}
