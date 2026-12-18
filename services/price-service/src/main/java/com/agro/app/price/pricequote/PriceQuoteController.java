package com.agro.app.price.pricequote;

import com.agro.app.price.common.CurrentUser;
import com.agro.app.price.pricequote.dto.PriceQuoteRequest;
import com.agro.app.price.pricequote.dto.PriceQuoteResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/price-quotes")
@RequiredArgsConstructor
public class PriceQuoteController {

    private final PriceQuoteService priceQuoteService;

    @PostMapping
    public ResponseEntity<PriceQuoteResponse> addPriceQuote(@Valid @RequestBody PriceQuoteRequest priceQuoteRequest,
                                                            @AuthenticationPrincipal Jwt jwt){

        UUID userId = CurrentUser.id(jwt);
        PriceQuoteResponse created = priceQuoteService.createPriceQuote(priceQuoteRequest, userId);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.priceQuoteId())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PriceQuoteResponse> getPriceQuote(@PathVariable Long id){
        PriceQuoteResponse priceQuoteResponse = priceQuoteService.getPriceQuote(id);
        return ResponseEntity.ok(priceQuoteResponse);
    }
}
