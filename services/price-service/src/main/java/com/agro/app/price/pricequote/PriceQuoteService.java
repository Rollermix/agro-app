package com.agro.app.price.pricequote;

import com.agro.app.price.pricequote.dto.PriceQuoteRequest;
import com.agro.app.price.pricequote.dto.PriceQuoteResponse;
import com.agro.app.price.product.Product;
import com.agro.app.price.product.ProductService;
import com.agro.app.price.purchasepoint.PurchasePoint;
import com.agro.app.price.purchasepoint.PurchasePointNotActiveException;
import com.agro.app.price.purchasepoint.PurchasePointService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PriceQuoteService {
    private final PriceQuoteRepository priceQuoteRepository;
    private final PurchasePointService purchasePointService;
    private final ProductService productService;

    @Transactional
    public PriceQuoteResponse createPriceQuote(PriceQuoteRequest priceQuoteRequest) {

        PurchasePoint purchasePoint = purchasePointService.findById(priceQuoteRequest.purchasePointId());
        if(!purchasePoint.isActive()){
            throw new PurchasePointNotActiveException(purchasePoint.getPurchasePointId());
        }
        Product product = productService.findById(priceQuoteRequest.productId());
        PriceQuote priceQuote = priceQuoteRequest.toPriceQuote(purchasePoint,product);
        PriceQuote savedPriceQuote = priceQuoteRepository.save(priceQuote);
        return PriceQuoteResponse.mapToResponse(savedPriceQuote);
    }

    @Transactional(readOnly = true)
    public PriceQuoteResponse getPriceQuote(Long id) {
        PriceQuote priceQuote = priceQuoteRepository.findById(id).orElseThrow(() -> new PriceQuoteNotFoundException(id));
        return PriceQuoteResponse.mapToResponse(priceQuote);
    }
}
