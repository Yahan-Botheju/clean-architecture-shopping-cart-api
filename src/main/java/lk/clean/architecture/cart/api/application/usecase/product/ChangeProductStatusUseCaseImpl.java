package lk.clean.architecture.cart.api.application.usecase.product;

import lk.clean.architecture.cart.api._domain.models.Product;
import lk.clean.architecture.cart.api._domain.repositories.ProductRepository;
import lk.clean.architecture.cart.api.application.exception.ProductNotFoundException;
import lk.clean.architecture.cart.api.application.records.product.commands.ChangeProductStatusCommand;
import lk.clean.architecture.cart.api.application.records.product.results.ChangeProductStatusResult;
import lk.clean.architecture.cart.api.application.records.separation_results.MoneyResult;

public class ChangeProductStatusUseCaseImpl implements ChangeProductStatusUseCase {

    //inject required dependencies
    private final ProductRepository productRepository;

    public ChangeProductStatusUseCaseImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    //change product-status
    @Override
    public ChangeProductStatusResult productStatus(ChangeProductStatusCommand changeProductStatusCommand) {

        Product product = productRepository.findById(changeProductStatusCommand.productId())
                .orElseThrow(() -> new ProductNotFoundException("Product not found!"));

        //check product current status
        if(!product.isProductAvailable() && changeProductStatusCommand.productStatus() != null) {
            throw new IllegalStateException("Product already in inactive state!");
        }
        if(changeProductStatusCommand.productStatus() != null && product.isProductAvailable()) {
            throw new IllegalStateException("Product already in active state!");
        }

        //change product-status through domain
        product.changeProductStatus(changeProductStatusCommand.productStatus());

        Product savedProduct = productRepository.save(product);

        return new ChangeProductStatusResult(
                savedProduct.getProductId(),
                savedProduct.getProductName(),
                savedProduct.getProductDescription(),
                new MoneyResult(savedProduct.getProductPrice().amount(), savedProduct.getProductPrice().currency()),
                savedProduct.isProductAvailable()
        );
    }
}
