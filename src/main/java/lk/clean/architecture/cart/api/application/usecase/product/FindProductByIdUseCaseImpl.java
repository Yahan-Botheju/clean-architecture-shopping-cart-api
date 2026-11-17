package lk.clean.architecture.cart.api.application.usecase.product;

import lk.clean.architecture.cart.api._domain.repositories.ProductRepository;

public class FindProductByIdUseCaseImpl implements FindProductByIdUseCase {

    //inject required dependencies
    private final ProductRepository productRepository;

    public FindProductByIdUseCaseImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
}
