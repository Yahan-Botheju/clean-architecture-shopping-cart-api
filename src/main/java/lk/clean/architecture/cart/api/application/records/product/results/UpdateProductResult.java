package lk.clean.architecture.cart.api.application.records.product.results;

import lk.clean.architecture.cart.api.application.records.separation_results.MoneyResult;

import java.util.UUID;

public record UpdateProductResult(
        UUID productId,
        String productName,
        String productDescription,
        MoneyResult productPrice,
        boolean isProductAvailable
) {
    public UpdateProductResult{
        if (productId == null) {
            throw new IllegalArgumentException("productId cannot be empty");
        }
        if(productName.trim().isBlank()){
            throw new IllegalArgumentException("productName cannot be empty");
        }
    }
}
