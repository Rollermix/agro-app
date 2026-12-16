package com.agro.app.price.product;

import com.agro.app.price.product.dto.ProductRequest;
import com.agro.app.price.product.dto.ProductResponse;
import lombok.RequiredArgsConstructor;
import org.hibernate.exception.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    @Transactional(readOnly = true)
    public List<ProductResponse> getProducts() {
        return productRepository.findAll().stream()
                .map(ProductResponse::mapToResponse)
                .toList();
    }

    @Transactional
    public ProductResponse createProduct(ProductRequest productRequest) {
        Product productFromRequest = productRequest.toProduct();

        if (productRepository.existsByProductName(productFromRequest.getProductName())) {
            throw new ProductAlreadyExistsException(productFromRequest.getProductName());
        }

        try {
            return ProductResponse.mapToResponse(productRepository.save(productFromRequest));
        } catch (DataIntegrityViolationException e) {
            if (isProductNameUniqueViolation(e)) {
                throw new ProductAlreadyExistsException(productFromRequest.getProductName());
            }
            throw new RuntimeException("Faced unexpected error", e);
        }
    }

    @Transactional(readOnly = true)
    public ProductResponse getProduct(Long productId) {
        return productRepository.findById(productId)
                .map(ProductResponse::mapToResponse)
                .orElseThrow(() -> new ProductNotFoundException(productId));
    }

    private boolean isProductNameUniqueViolation(DataIntegrityViolationException e) {
        return e.getCause() instanceof ConstraintViolationException cve
                && Product.UQ_PRODUCT_NAME.equalsIgnoreCase(cve.getConstraintName());
    }

    public Product findById(Long productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException(productId));
    }
}
