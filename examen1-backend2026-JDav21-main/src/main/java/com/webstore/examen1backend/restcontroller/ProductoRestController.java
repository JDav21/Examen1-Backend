package com.webstore.examen1backend.restcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import com.webstore.examen1backend.business.ProductoBusiness;
import com.webstore.examen1backend.dto.ProductoDTO;



@RestController
@RequestMapping("/productos")
@CrossOrigin(origins = "*")
public class ProductoRestController {

    @Autowired
    private ProductoBusiness productoBusiness;

    @PostMapping("/insertar")
    public Object insertar(@Valid @RequestBody ProductoDTO productoDTO, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return bindingResult.getAllErrors();
        }

        return productoBusiness.insertar(productoDTO);
    }


    
}
