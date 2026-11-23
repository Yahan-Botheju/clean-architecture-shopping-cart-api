package lk.clean.architecture.cart.api.web.webMappers.product;

import org.junit.jupiter.api.BeforeEach;
import org.mapstruct.factory.Mappers;

public class ProductMoneyMapperTest {

    //inject required dependencies
    private ProductMoneyMapper productMoneyMapper;

    @BeforeEach
    void setUp() {
        productMoneyMapper = Mappers.getMapper(ProductMoneyMapper.class);
    }
}
