package org.example.models;

public class Usuario extends Pessoa {

    public Usuario(String matricula, String nome){
        super(matricula, nome);
        setQuantidadeMaximaDeLivros(2);
    }

    public boolean pegarLivroEmprestado(){
        if(getQuantidadeMaximaDeLivros() > 0) {
            setQuantidadeMaximaDeLivros(getQuantidadeMaximaDeLivros() - 1);
            System.out.println("Usuario pegou um livro emprestado e tem " + getQuantidadeMaximaDeLivros() + " restantes");
            return true;
        } else {
            System.out.println("Sinto muito pai, cabou seu limite");
        }
        return false;
    }

    public boolean devolverLivroEmprestado(){
        if(getQuantidadeMaximaDeLivros() < 2) {
            setQuantidadeMaximaDeLivros(getQuantidadeMaximaDeLivros() + 1);
            System.out.println("Usuario devolveu um livro emprestado e tem " + getQuantidadeMaximaDeLivros() + " restantes");
            return true;
        } else {
            System.out.println("Sinto muito pai, algo deu errado, voce nem tem livro pa devolver esse é seu");
            return false;
        }
    }
}
