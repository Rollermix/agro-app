package com.agro.app.price.purchasepoint;

import com.agro.app.price.purchasepoint.dto.PurchasePointRequest;
import com.agro.app.price.purchasepoint.dto.PurchasePointResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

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
    public ResponseEntity<PurchasePointResponse> createPurchasePoint(@Valid @RequestBody PurchasePointRequest purchasePointRequest){
        PurchasePointResponse created = purchasePointService.createPurchasePoint(purchasePointRequest);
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
