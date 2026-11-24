package lk.clean.architecture.cart.api.web.webMappers.product;

import lk.clean.architecture.cart.api.application.records.separation_results.MoneyCommand;
import lk.clean.architecture.cart.api.web.DTOs.product.request.separation_records.ProductMoneyRequestDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class ProductMoneyMapperTest {

    //inject required dependencies
    private ProductMoneyMapper productMoneyMapper;

    @BeforeEach
    void setUp() {
        productMoneyMapper = Mappers.getMapper(ProductMoneyMapper.class);
    }

    //test request to command money
    @Test
    void shouldMapProductMoneyRequestDTOToMoneyCommand() {
        //mock inputs
        BigDecimal amount = new BigDecimal("1500.00");
        String currency = "LKR";

        //set values
        ProductMoneyRequestDTO productMoneyReqDTO = new ProductMoneyRequestDTO();
        productMoneyReqDTO.setAmount(amount);
        productMoneyReqDTO.setCurrency(currency);

        //mappings
        MoneyCommand command = productMoneyMapper.toUpdateProductMoneyCommand(productMoneyReqDTO);

        //expectations
        assertNotNull(command, "Mapped MoneyCommand should not be null");
        assertEquals(amount, command.amount(), "Amount should match");
        assertEquals(currency, command.currency(), "Currency should match");
    }
}
