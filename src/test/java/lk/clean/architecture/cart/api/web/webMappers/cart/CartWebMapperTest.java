package lk.clean.architecture.cart.api.web.webMappers.cart;

import lk.clean.architecture.cart.api.application.records.cart.commands.CreateCartCommand;
import lk.clean.architecture.cart.api.web.DTOs.cart.request.CreateCartRequestDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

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

    //test create-cart-command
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
}
