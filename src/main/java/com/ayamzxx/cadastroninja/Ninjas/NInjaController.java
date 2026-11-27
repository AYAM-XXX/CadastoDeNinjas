package com.ayamzxx.cadastroninja.Ninjas;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class NInjaController {
    @GetMapping("/boasVindas")
    public String boasVindas(){
        return "<h1>Ola Mundo</br><br>Essa é minha primeira mensagem eu quebrei a maldição";
    }
}
