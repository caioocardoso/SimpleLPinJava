package org.example.models;

public class Emprestimo {
    private int id;
    private Livro livro;
    private Pessoa pessoa;

    public Emprestimo(int id) {
        this.id = id;
    }

    public boolean realizarEmprestimo(Livro livro, Funcionario pessoa){
        if(livro.realizarEmprestimo())
            if(pessoa.pegarLivroEmprestado()) {
                this.livro = livro;
                this.pessoa = pessoa;
                return true;
            }
        return false;
    }

    public boolean realizarEmprestimo(Livro livro, Usuario pessoa){
        if(livro.realizarEmprestimo())
            if(pessoa.pegarLivroEmprestado()) {
                this.livro = livro;
                this.pessoa = pessoa;
                return true;
            }
        return false;
    }

    @Override
    public String toString(){
        return "id: " + id + "livro: " + livro.getTitulo() + "Pessoa: " + pessoa.getNome();
    }
}
