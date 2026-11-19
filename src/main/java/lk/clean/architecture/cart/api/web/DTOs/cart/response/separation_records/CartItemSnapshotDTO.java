package lk.clean.architecture.cart.api.web.DTOs.cart.response.separation_records;

import lk.clean.architecture.cart.api.application.records.separation_results.MoneyResult;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class CartItemSnapshotDTO {
    private UUID productId;
    private String productName;
    private String productDescription;
    private int quantity;
    private MoneyResult unitPrice;
    private boolean isAvailable;
    private CartMoneyResponseDTO subTotal;
}
