package lk.clean.architecture.cart.api.application.usecase.product;

import lk.clean.architecture.cart.api.application.records.product.commands.FindProductCommand;

public interface FindProductByIdUseCase {

    //get single product related to its id
    FindProductCommand findProduct(FindProductCommand findProductCommand);
}
