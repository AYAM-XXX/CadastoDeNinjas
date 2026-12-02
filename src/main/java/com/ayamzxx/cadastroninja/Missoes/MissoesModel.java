package com.ayamzxx.cadastroninja.Missoes;

import com.ayamzxx.cadastroninja.Ninjas.NinjaModel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "tb_missoes")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class MissoesModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "nome")
    private  String nome;
    @Column(name = "dificuldade")
    private String  dificuldade;
    @OneToMany(mappedBy = "missoes")
    @Column(name = "ninjas")
    // uma missao pode ter varios ninjas
    private List<NinjaModel> ninjas;
}
