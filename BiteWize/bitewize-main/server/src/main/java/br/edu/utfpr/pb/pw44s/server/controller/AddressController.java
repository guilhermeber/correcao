package br.edu.utfpr.pb.pw44s.server.controller;

import br.edu.utfpr.pb.pw44s.server.dto.AddressDTO;
import br.edu.utfpr.pb.pw44s.server.model.Address;
import br.edu.utfpr.pb.pw44s.server.repository.AddressRepository;
import br.edu.utfpr.pb.pw44s.server.service.ICrudService;
import org.modelmapper.ModelMapper;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("address")
public class AddressController extends CrudController<Address, AddressDTO, Long > {
    public AddressController(Class<Address> typeClass, Class<AddressDTO> typeDtoClass) {
        super(typeClass, typeDtoClass);
    }

    @Override
    protected ICrudService<Address, Long> getService() {
        return null;
    }

    @Override
    protected ModelMapper getModelMapper() {
        return null;
    }
}
