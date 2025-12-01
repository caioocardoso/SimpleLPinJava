package org.example.models;

public class Livro {
    private String codigo;
    private String titulo;
    private String autor;
    private int quantidadeDeLivros;

    public Livro(String codigo, String titulo, String autor) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
    }

    public int getQuantidadeDeLivros() {
        return quantidadeDeLivros;
    }

    public void setQuantidadeDeLivros(int quantidadeDeLivros) {
        this.quantidadeDeLivros = quantidadeDeLivros;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public boolean realizarEmprestimo(){
        if(quantidadeDeLivros > 0){
            quantidadeDeLivros = quantidadeDeLivros - 1;
            return true;
        }else return false;
    }

    public void realizarDevolução(){
        quantidadeDeLivros = quantidadeDeLivros + 1;
    }
}
