package lk.clean.architecture.cart.api.web.DTOs.product.request;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FindProductByIdRequestDTO {
    @NotNull(message = "Product ID cannot be empty!")
    private UUID productId;
}
