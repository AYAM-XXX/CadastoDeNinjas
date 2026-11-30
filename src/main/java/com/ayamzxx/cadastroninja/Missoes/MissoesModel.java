package com.ayamzxx.cadastroninja.Missoes;

import com.ayamzxx.cadastroninja.Ninjas.NinjaModel;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "tb_missoes")
public class MissoesModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private  String nome;
    private String  dificuldade;
    @OneToMany(mappedBy = "missoes")
    // uma missao pode ter varios ninjas
    private List<NinjaModel> nijas;
}
