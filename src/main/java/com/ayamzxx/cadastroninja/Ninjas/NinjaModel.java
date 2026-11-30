package com.ayamzxx.cadastroninja.Ninjas;

import com.ayamzxx.cadastroninja.Missoes.MissoesModel;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "tb_cadastro_de_ninjas")
public class NinjaModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    private int idade;
    @ManyToOne
    @JoinColumn(name = "missoes_id")
    //varios ninja pode ter uma missao
    private MissoesModel missoes;
    // versionamento dessa model teste git amend

    public NinjaModel() {
    }

    public NinjaModel(String name, int idade, String email) {
        this.name = name;
        this.idade = idade;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }
}

