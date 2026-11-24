package lk.clean.architecture.cart.api.web.webMappers.product;

import lk.clean.architecture.cart.api.application.records.product.commands.CreateProductCommand;
import lk.clean.architecture.cart.api.web.DTOs.product.request.CreateProductRequestDTO;
import lk.clean.architecture.cart.api.web.DTOs.product.request.separation_records.ProductMoneyRequestDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import org.springframework.test.util.ReflectionTestUtils;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class ProductWebMapperTest {

    //inject required dependencies
    private ProductWebMapperImpl productWebMapper;
    private ProductMoneyMapper productMoneyMapper;

    @BeforeEach
    void setUp() {
        productMoneyMapper = Mappers.getMapper(ProductMoneyMapper.class);
        productWebMapper = (ProductWebMapperImpl) Mappers.getMapper(ProductWebMapper.class);

        ReflectionTestUtils.setField(productWebMapper, "productMoneyMapper", productMoneyMapper);
    }

    /* __CREATE_PRODUCT__ */

    //request to command
    @Test
    void shouldMapToCreateProductCommand() {
        //mock inputs
        BigDecimal amount = new BigDecimal("1500.00");
        String currency = "LKR";

        //set to money request object
        ProductMoneyRequestDTO moneyRequestDTO = new ProductMoneyRequestDTO();
        moneyRequestDTO.setAmount(amount);
        moneyRequestDTO.setCurrency(currency);

        //set to request object
        CreateProductRequestDTO requestDTO = new CreateProductRequestDTO();
        requestDTO.setProductName("Test-ProductName");
        requestDTO.setProductDescription("Test-ProductDescription");
        requestDTO.setProductPrice(moneyRequestDTO);

        //mappings
        CreateProductCommand command = productWebMapper.toCreateProductCommand(requestDTO);

        //expectations
        assertNotNull(command, "Mapped CreateProductCommand should not be null");
        assertEquals("Test-ProductName", command.productName(), "Product name should match");
        assertEquals("Test-ProductDescription", command.productDescription(), "Product description should match");
        assertNotNull(command.productPrice(), "Product price should not be null");
        assertEquals(amount, command.productPrice().amount(), "Price amount should match");
        assertEquals(currency, command.productPrice().currency(), "Price currency should match");
    }
}
