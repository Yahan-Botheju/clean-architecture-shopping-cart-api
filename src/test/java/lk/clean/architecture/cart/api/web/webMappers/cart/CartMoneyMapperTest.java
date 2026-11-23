package lk.clean.architecture.cart.api.web.webMappers.cart;

import lk.clean.architecture.cart.api.application.records.separation_results.MoneyResult;
import lk.clean.architecture.cart.api.web.DTOs.cart.response.separation_records.CartMoneyResponseDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.math.BigDecimal;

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
        assertEquals(new BigDecimal("1500.00"), moneyResponseDTO.getAmount(),  "Amount should be 1500");
        assertEquals("LKR", moneyResponseDTO.getCurrency(), "Currency should be LKR");
    }
}
