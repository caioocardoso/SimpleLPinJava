package org.example.models;

public class Funcionario extends Pessoa {
    String setor;

    public Funcionario(String matricula, String nome, String setor) {
        super(matricula, nome);
        this.setor = setor;
    }

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }

    public boolean pegarLivroEmprestado() {
        if (getQuantidadeMaximaDeLivros() > 0) {
            setQuantidadeMaximaDeLivros(getQuantidadeMaximaDeLivros() - 1);
            System.out.println("Funcionario pegou um livro emprestado e tem " + getQuantidadeMaximaDeLivros() + " restantes");
            return true;
        }

        System.out.println("Sinto muito pai, cabou seu limite");
        return false;
    }

    public void devolverLivroEmprestado() {
        setQuantidadeMaximaDeLivros(getQuantidadeMaximaDeLivros() + 1);
        System.out.println("Usuario devolveu um livro emprestado e tem " + getQuantidadeMaximaDeLivros() + " restantes");
    }
}
