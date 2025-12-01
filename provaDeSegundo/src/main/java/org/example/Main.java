package org.example;

import org.example.models.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Biblioteca alexandria = new Biblioteca();
        Usuario usuario = new Usuario("1", "Gustavo");
        Funcionario funcionario = new Funcionario("1", "Barto",
                "TI");
        Livro livro = new Livro("1", "O Auto da Compadecida",
                "Ariano Suassuna");

        livro.setQuantidadeDeLivros(2); // CAIO QUE ADICIONOU PQ PROF ESQUECEU
        funcionario.setQuantidadeMaximaDeLivros(2); // CAIO QUE ADICIONOU PQ PROF ESQUECEU

        alexandria.addLivro(livro);
        alexandria.addPessoa(usuario);
        alexandria.addPessoa(funcionario);
        Emprestimo emprestimo = new Emprestimo(1);
        if (emprestimo.realizarEmprestimo(livro, funcionario)) {
            if (alexandria.addEmprestimo(emprestimo)) {
                System.out.println("Emprestimo realizado com sucesso!");
            }
        }
        Emprestimo emprestimo2 = new Emprestimo(2);
        if (emprestimo2.realizarEmprestimo(livro, usuario)) {
            if (alexandria.addEmprestimo(emprestimo2)) {
                System.out.println("Emprestimo realizado com sucesso !");
            }
        }
        alexandria.listarEmprestimos();
    }
}