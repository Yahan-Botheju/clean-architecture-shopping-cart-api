package lk.clean.architecture.cart.api.web.webMappers.cart;

import lk.clean.architecture.cart.api.application.records.cart.commands.AddItemToCartCommand;
import lk.clean.architecture.cart.api.application.records.cart.commands.CreateCartCommand;
import lk.clean.architecture.cart.api.application.records.cart.commands.GetCartCommand;
import lk.clean.architecture.cart.api.application.records.cart.results.AddItemToCartResult;
import lk.clean.architecture.cart.api.application.records.cart.results.CreateCartResult;
import lk.clean.architecture.cart.api.application.records.separation_results.MoneyResult;
import lk.clean.architecture.cart.api.web.DTOs.cart.request.AddItemToCartRequestDTO;
import lk.clean.architecture.cart.api.web.DTOs.cart.request.CreateCartRequestDTO;
import lk.clean.architecture.cart.api.web.DTOs.cart.response.AddItemToCartResponseDTO;
import lk.clean.architecture.cart.api.web.DTOs.cart.response.CreateCartResponseDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import org.springframework.test.util.ReflectionTestUtils;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class CartWebMapperTest {

    //inject mappers
    private CartWebMapperImpl cartWebMapper;
    private CartMoneyMapper cartMoneyMapper;

    @BeforeEach
    void setUp() {
        cartMoneyMapper = Mappers.getMapper(CartMoneyMapper.class);
        cartWebMapper = (CartWebMapperImpl) Mappers.getMapper(CartWebMapper.class);

        //inject cart money mapper to cart-web-mapper
        ReflectionTestUtils.setField(cartWebMapper, "cartMoneyMapper", cartMoneyMapper);
    }

    /* __CREATE_CART__ */

    //test req-dto to create-cart-command
    @Test
    void shouldMapToCreateCartCommand() {
        //create req-dto obj
        CreateCartRequestDTO requestDTO = new CreateCartRequestDTO();
        //set req-value
        requestDTO.setCurrency("LKR");

        //map to use-case
        CreateCartCommand command = cartWebMapper.toCreateCartCommand(requestDTO);

        //expectations
        assertNotNull(command);
        assertEquals("LKR", command.currency());
    }

    //test result to response-dto
    @Test
    void shouldMapToCreateCartResponseDTO() {
        //mock result class
        UUID cartId = UUID.randomUUID();
        CreateCartResult result = new CreateCartResult(cartId, "LKR", true);

        //to response
        CreateCartResponseDTO responseDTO = cartWebMapper.toCreateCartResponseDTO(result);

        //expectations
        assertNotNull(responseDTO);
        assertEquals(cartId, responseDTO.getCartId());
        assertEquals("LKR", responseDTO.getCurrency());
        assertTrue(responseDTO.isCartEmpty(), "Cart should be empty");
    }

    /* __ADD_ITEM_TO_CART__ */

    //requestDTO to command
    @Test
    void shouldMapToAddItemToCartCommand() {
        UUID cartId = UUID.randomUUID();
        UUID productId = UUID.randomUUID();
        int quantity = 2;

        //set mock values to requestDTO
        AddItemToCartRequestDTO requestDTO = new AddItemToCartRequestDTO();
        requestDTO.setProductId(productId);
        requestDTO.setQuantity(quantity);

        //mapping
        AddItemToCartCommand command = cartWebMapper.toAddItemToCartCommand(cartId, requestDTO);

        //expectations
        assertNotNull(command);
        assertEquals(cartId, command.cartId(), "Cart id should be the same as the one given");
        assertEquals(productId, command.productId(), "Product id should be the same as the one given");
        assertEquals(2, command.quantity(), "Quantity should be the same as the one given");
    }

    //test result to response
    @Test
    void shouldMapToAddItemToCartResponseDTO() {
        //mock values
        UUID cartId = UUID.randomUUID();
        UUID productId = UUID.randomUUID();
        int quantity = 2;
        MoneyResult subtotal = new MoneyResult(new BigDecimal("200.00"), "LKR");

        //set mock values to separation class
        AddItemToCartResult result = new AddItemToCartResult(cartId, productId, quantity, subtotal);

        //to responseDTO
        AddItemToCartResponseDTO responseDTO = cartWebMapper.toAddItemToCartResponseDTO(result);

        //expectations-responses
        assertNotNull(responseDTO);
        assertEquals(cartId, responseDTO.getCartId(),  "Cart id should be the same as the one given");
        assertEquals(productId, responseDTO.getProductId(),   "Product id should be the same as the one given");
        assertEquals(2, responseDTO.getQuantity(), "Quantity should be 2");
        assertNotNull(responseDTO.getSubtotal(), "Sub total should be 200");
        assertEquals(new BigDecimal("200.00"), responseDTO.getSubtotal().getAmount());
        assertEquals("LKR", responseDTO.getSubtotal().getCurrency());
    }

    /* __GET_CART__ */

    //test cart-request
    @Test
    void shouldMapToGetCartCommand() {
        UUID cartId = UUID.randomUUID();

        //mapping
        GetCartCommand command = cartWebMapper.toGetCartCommand(cartId);

        //expectations
        assertNotNull(command);
        assertEquals(cartId, command.cartId());
    }
}
