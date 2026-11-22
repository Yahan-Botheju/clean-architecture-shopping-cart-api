package lk.clean.architecture.cart.api.web.webMappers.cart;

import org.junit.jupiter.api.BeforeEach;
import org.mapstruct.factory.Mappers;
import org.springframework.test.util.ReflectionTestUtils;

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
}
