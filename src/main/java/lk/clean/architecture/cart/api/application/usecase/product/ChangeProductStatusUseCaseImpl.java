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
        if(!product.isProductAvailable() && !changeProductStatusCommand.productStatus()) {
            throw new IllegalStateException("Product already in inactive state!");
        }
        if(changeProductStatusCommand.productStatus() && product.isProductAvailable()) {
            throw new IllegalStateException("Product already in inactive state!");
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
