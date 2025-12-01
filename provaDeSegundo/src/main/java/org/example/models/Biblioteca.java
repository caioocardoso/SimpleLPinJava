package org.example.models;

public class Biblioteca {
    Livro[] livros = new Livro[5];
    Pessoa[] pessoas = new Pessoa[2];
    Emprestimo[] emprestimos = new Emprestimo[10];

    public boolean addPessoa(Pessoa pessoa) {
        for (int i = 0; i < pessoas.length; i++) {
            if (pessoas[i] == null) {
                pessoas[i] = pessoa;
                return true;
            }
        }
        return false;
    }
    public boolean addLivro(Livro livro) {
        for (int i = 0; i < livros.length; i++) {
            if (livros[i] == null) {
                livros[i] = livro;
                return true;
            }
        }
        return false;
    }
    public boolean addEmprestimo(Emprestimo emprestimo) {
        for (int i = 0; i < emprestimos.length; i++) {
            if (emprestimos[i] == null) {
                emprestimos[i] = emprestimo;
                return true;
            }
        }
        return false;
    }
    public void listarEmprestimos() {
        for (int i = 0; i < emprestimos.length; i++) {
            if (emprestimos[i] != null) {
                System.out.println(emprestimos[i].toString());
            }
        }
    }
}
