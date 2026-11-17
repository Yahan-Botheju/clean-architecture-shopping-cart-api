package lk.clean.architecture.cart.api.web.DTOs.product.response;

import lk.clean.architecture.cart.api._domain.models.Money;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FindProductByIdResponseDTO {
    private UUID productId;
    private String productName;
    private String productDescription;
    private Money productPrice;
    private boolean isProductAvailable;
}
