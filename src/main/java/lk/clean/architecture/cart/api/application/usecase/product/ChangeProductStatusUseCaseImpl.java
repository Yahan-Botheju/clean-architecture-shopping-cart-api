package lk.clean.architecture.cart.api.application.usecase.product;

import lk.clean.architecture.cart.api._domain.repositories.ProductRepository;

public class ChangeProductStatusUseCaseImpl implements ChangeProductStatusUseCase {

    //inject required dependencies
    private final ProductRepository productRepository;

    public ChangeProductStatusUseCaseImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
}
