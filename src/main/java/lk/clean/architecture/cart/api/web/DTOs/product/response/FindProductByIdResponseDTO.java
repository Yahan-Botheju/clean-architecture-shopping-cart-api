package lk.clean.architecture.cart.api.web.DTOs.product.response;

import lk.clean.architecture.cart.api._domain.models.Money;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
public class FindProductByIdResponseDTO {
    private UUID productId;
    private String productName;
    private String productDescription;
    private Money productPrice;
    private boolean isProductAvailable;
}
