package lk.clean.architecture.cart.api.web.webMappers.cart;

import org.junit.jupiter.api.BeforeEach;
import org.mapstruct.factory.Mappers;

public class CartMoneyMapperTest {

    //inject required dependencies
    private CartMoneyMapper cartMoneyMapper;

    @BeforeEach
    void setUp() {
        cartMoneyMapper = Mappers.getMapper(CartMoneyMapper.class);
    }
}
