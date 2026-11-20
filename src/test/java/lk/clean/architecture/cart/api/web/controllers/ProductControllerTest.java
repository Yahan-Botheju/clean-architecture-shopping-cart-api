package lk.clean.architecture.cart.api.web.controllers;

import lk.clean.architecture.cart.api.application.usecase.product.ChangeProductStatusUseCase;
import lk.clean.architecture.cart.api.application.usecase.product.CreateProductUseCase;
import lk.clean.architecture.cart.api.application.usecase.product.FindProductByIdUseCase;
import lk.clean.architecture.cart.api.application.usecase.product.UpdateProductUseCase;
import lk.clean.architecture.cart.api.web.webMappers.product.ProductWebMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

@WebMvcTest(ProductController.class)
public class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    //inject mock dependencies

    @MockitoBean
    private CreateProductUseCase createProductUseCase;
    @MockitoBean
    private UpdateProductUseCase updateProductUseCase;
    @MockitoBean
    private FindProductByIdUseCase findProductByIdUseCase;
    @MockitoBean
    private ChangeProductStatusUseCase changeProductStatusUseCase;
    @MockitoBean
    private ProductWebMapper productWebMapper;
}
