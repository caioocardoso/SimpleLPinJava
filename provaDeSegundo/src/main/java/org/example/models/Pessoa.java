package org.example.models;

public class Pessoa {
    private String matricula;
    private String nome;
    private int quantidadeMaximaDeLivros;

    public Pessoa(){}

    public Pessoa(String matricula, String nome){
        this.nome = nome;
        this.matricula = matricula;
        quantidadeMaximaDeLivros = 0;
    }

    public int getQuantidadeMaximaDeLivros() {
        return quantidadeMaximaDeLivros;
    }

    public void setQuantidadeMaximaDeLivros(int quantidadeMaximaDeLivros) {
        this.quantidadeMaximaDeLivros = quantidadeMaximaDeLivros;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getNome(){
        return nome;
    }

    public void setNome(String nome){
        this.nome = nome;
    }
}
