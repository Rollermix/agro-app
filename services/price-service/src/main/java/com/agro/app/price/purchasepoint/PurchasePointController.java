package com.agro.app.price.purchasepoint;

import com.agro.app.price.common.CurrentUser;
import com.agro.app.price.purchasepoint.dto.PurchasePointRequest;
import com.agro.app.price.purchasepoint.dto.PurchasePointResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/purchase-points")
@RequiredArgsConstructor
public class PurchasePointController {

    private final PurchasePointService purchasePointService;

    @GetMapping
    public ResponseEntity<List<PurchasePointResponse>> getPurchasePoints(){
        return ResponseEntity.ok(purchasePointService.getPurchasePoints());
    }

    @PostMapping
    public ResponseEntity<PurchasePointResponse> createPurchasePoint
            (@Valid @RequestBody PurchasePointRequest purchasePointRequest,
            @AuthenticationPrincipal Jwt jwt){

        UUID userId = CurrentUser.id(jwt);;


        PurchasePointResponse created = purchasePointService.createPurchasePoint(purchasePointRequest, userId);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.purchasePointId())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @GetMapping("/{purchasePointId}")
    public ResponseEntity<PurchasePointResponse> getPurchasePoint(@PathVariable Long purchasePointId){
        return ResponseEntity.ok(purchasePointService.getPurchasePoint(purchasePointId));
    }
}
