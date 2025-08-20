package br.com.rooban.literalura.model;

import jakarta.persistence.*;

@Entity
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String idioma;
    private Integer numeroDeDownload;

    @ManyToOne
    private Autor autor;

    public Livro() {}

    public Livro(String titulo, String idioma, Integer numeroDeDownload, Autor autor) {
        this.titulo = titulo;
        this.idioma = idioma;
        this.numeroDeDownload = numeroDeDownload;
        this.autor = autor;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getIdioma() { return idioma; }
    public void setIdioma(String idioma) { this.idioma = idioma; }
    public Integer getNumeroDeDownload() { return numeroDeDownload; }
    public void setNumeroDeDownload(Integer numeroDeDownload) { this.numeroDeDownload = numeroDeDownload; }
    public Autor getAutor() { return autor; }
    public void setAutor(Autor autor) { this.autor = autor; }
}
