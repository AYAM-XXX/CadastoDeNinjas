package com.ayamzxx.cadastroninja.Ninjas;

import jakarta.persistence.GeneratedValue;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
public class NInjaController {
    @GetMapping("/boasVindas")
    public String boasVindas(){
        return "<h1>Ola Mundo</br><br>Essa é minha primeira mensagem eu quebrei a maldição";
    }

    // adicionar ninja por id
    @PostMapping("/crias")
    public String  criarNinja(){
        return "ninja criado";
    }

    //procurar nminja por id
    @GetMapping("/mostrar")
    public String  mostrarNinja(){
        return "ninja buscado";
    }
    // alterar dados  dos ninjas
    @PutMapping("/atualizar")
    public String  atualizarNinja(){
        return "ninja atualizado";
    }

    //deletar ninjas
    @DeleteMapping("/deletar")
    public String  deletarNinja(){
        return "ninja deletado";
    }


}
