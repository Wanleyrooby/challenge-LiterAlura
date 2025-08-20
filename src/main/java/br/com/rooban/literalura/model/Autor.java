package br.com.rooban.literalura.model;

import jakarta.persistence.*;

@Entity
public class Autor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private Integer anoDeNascimento;
    private Integer anoDeFalecimento;

    public Autor() {} // construtor vazio obrigatório para o JPA

    public Autor(String nome, Integer anoDeNascimento, Integer anoDeFalecimento) {
        this.nome = nome;
        this.anoDeNascimento = anoDeNascimento;
        this.anoDeFalecimento = anoDeFalecimento;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public Integer getAnoDeNascimento() { return anoDeNascimento; }
    public void setAnoDeNascimento(Integer anoDeNascimento) { this.anoDeNascimento = anoDeNascimento; }
    public Integer getAnoDeFalecimento() { return anoDeFalecimento; }
    public void setAnoDeFalecimento(Integer anoDeFalecimento) { this.anoDeFalecimento = anoDeFalecimento; }
}
