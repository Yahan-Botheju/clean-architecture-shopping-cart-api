package lk.clean.architecture.cart.api.web.DTOs.product.request;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
public class FindProductByIdRequestDTO {
    @NotNull(message = "Product ID cannot be empty!")
    private UUID productId;
}
