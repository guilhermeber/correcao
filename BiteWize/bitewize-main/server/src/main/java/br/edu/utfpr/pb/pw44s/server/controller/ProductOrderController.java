package br.edu.utfpr.pb.pw44s.server.controller;

import br.edu.utfpr.pb.pw44s.server.dto.ProductOrderDTO;
import br.edu.utfpr.pb.pw44s.server.model.ProductOrder;
import br.edu.utfpr.pb.pw44s.server.service.ICrudService;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("productOrder")
public class ProductOrderController extends CrudController<ProductOrder, ProductOrderDTO, Long> {
    public ProductOrderController(Class<ProductOrder> typeClass, Class<ProductOrderDTO> typeDtoClass) {
        super(typeClass, typeDtoClass);
    }

    @Override
    protected ICrudService<ProductOrder, Long> getService() {
        return null;
    }

    @Override
    protected ModelMapper getModelMapper() {
        return null;
    }
}
