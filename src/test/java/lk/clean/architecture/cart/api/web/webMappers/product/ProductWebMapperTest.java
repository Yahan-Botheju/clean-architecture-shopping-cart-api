package lk.clean.architecture.cart.api.web.webMappers.product;

import org.junit.jupiter.api.BeforeEach;
import org.mapstruct.factory.Mappers;
import org.springframework.test.util.ReflectionTestUtils;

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
}
