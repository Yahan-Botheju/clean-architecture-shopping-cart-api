package lk.clean.architecture.cart.api.application.usecase.product;

import lk.clean.architecture.cart.api._domain.models.Product;
import lk.clean.architecture.cart.api._domain.repositories.ProductRepository;
import lk.clean.architecture.cart.api.application.exception.ProductNotFoundException;
import lk.clean.architecture.cart.api.application.records.product.commands.FindProductCommand;
import lk.clean.architecture.cart.api.application.records.product.results.FindProductResult;

public class FindProductByIdUseCaseImpl implements FindProductByIdUseCase {

    //inject required dependencies
    private final ProductRepository productRepository;

    public FindProductByIdUseCaseImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    //find product-by-ID
    @Override
    public FindProductResult findProduct(FindProductCommand findProductCommand) {

        Product product = productRepository.findById(findProductCommand.productId())
                .orElseThrow(() -> new ProductNotFoundException("product not found!"));

        return new FindProductResult(
                product.getProductId(),
                product.getProductName(),
                product.getProductDescription(),
                product.getProductPrice(),
                product.isProductAvailable()
        );
    }
}
