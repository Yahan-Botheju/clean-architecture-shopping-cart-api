package lk.clean.architecture.cart.api.web.DTOs.product.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class ChangeProductStatusRequestDTO {
    @NotNull(message = "Product ID cannot be empty")
    private UUID productId;
    @NotNull(message = "Product state cannot be empty")
    private Boolean productStatus;
}
