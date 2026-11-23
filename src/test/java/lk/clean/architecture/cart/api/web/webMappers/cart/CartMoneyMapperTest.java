package lk.clean.architecture.cart.api.web.webMappers.cart;

import lk.clean.architecture.cart.api.application.records.separation_results.CartItemSnapshotResult;
import lk.clean.architecture.cart.api.application.records.separation_results.MoneyResult;
import lk.clean.architecture.cart.api.web.DTOs.cart.response.separation_records.CartItemSnapshotDTO;
import lk.clean.architecture.cart.api.web.DTOs.cart.response.separation_records.CartMoneyResponseDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class CartMoneyMapperTest {

    //inject required dependencies
    private CartMoneyMapper cartMoneyMapper;

    @BeforeEach
    void setUp() {
        cartMoneyMapper = Mappers.getMapper(CartMoneyMapper.class);
    }

    //test money result to responseDTO
    @Test
    void shouldMapMoneyResultToCartMoneyResponseDTO() {
        MoneyResult moneyResult = new MoneyResult(new BigDecimal("1500.00"), "LKR");

        //mapping
        CartMoneyResponseDTO moneyResponseDTO = cartMoneyMapper.toMoney(moneyResult);

        //expectations
        assertNotNull(moneyResponseDTO, "Object should not be null");
        assertEquals(new BigDecimal("1500.00"), moneyResponseDTO.getAmount(), "Amount should be 1500");
        assertEquals("LKR", moneyResponseDTO.getCurrency(), "Currency should be LKR");
    }

    //test snapshot result to dto
    @Test
    void shouldMapCartItemSnapshotResultToDTO() {
        //mock inputs
        UUID productId = UUID.randomUUID();
        String productName = "Test-ProductName";
        String productDescription = "Test-ProductDescription";
        int quantity = 2;
        MoneyResult unitPrice = new MoneyResult(new BigDecimal("500.00"), "LKR");
        boolean isAvailable = true;
        MoneyResult totalPrice = new MoneyResult(new BigDecimal("1000.00"), "LKR");

        //set values to record class
        CartItemSnapshotResult snapshotResult = new CartItemSnapshotResult(
                productId,
                productName,
                productDescription,
                quantity,
                unitPrice,
                isAvailable,
                totalPrice
        );

        //mapping
        CartItemSnapshotDTO cartSnapShotDto = cartMoneyMapper.toCartItemSnapshotDTO(snapshotResult);

        //expectations
        assertNotNull(cartSnapShotDto, "Object should not be null");
        assertEquals(productId, cartSnapShotDto.getProductId(), "Product ID should be the same as the one provided");
        assertEquals("Test-Item", cartSnapShotDto.getProductName(),  "Product name should be the same as the one provided");
        assertEquals(2, cartSnapShotDto.getQuantity(), "Quantity should be 2");
        assertEquals(new BigDecimal("500.00"), cartSnapShotDto.getUnitPrice().amount(), "Unit price should be 500.00");
        assertEquals(new BigDecimal("1000.00"), cartSnapShotDto.getSubTotal().getAmount(), "Sub total amount should be 1000.00");
    }
}
