package application;

import entities.Aluno;
import service.AlunoService;
import service.TurmaService;

import java.util.Scanner;

// Ponto de entrada do programa (Composition Root)
// Responsável por instanciar as dependências e orquestrar o fluxo principal
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Instanciação dos serviços — cada um com responsabilidade única (SRP)
        AlunoService alunoService = new AlunoService(); // gerencia cadastro individual
        TurmaService turmaService = new TurmaService(); // gerencia a turma e cálculos agregados

        System.out.print("Informe a quantidade de alunos: ");
        int quantidadeAlunos = sc.nextInt();

        // Loop de cadastro: para cada aluno, coleta dados e adiciona à turma
        for (int i = 0; i < quantidadeAlunos; i++) {
            Aluno aluno = alunoService.cadastrar(); // retorna objeto Aluno com média já calculada
            turmaService.adicionarAluno(aluno);     // adiciona à lista interna da turma
        }

        // Exibição dos resultados agregados da turma
        System.out.println("\n--- Resultados da Turma ---");
        turmaService.listagemOrdenada();                                          // listagem ordenada por média
        System.out.println("Média Geral: " + turmaService.calcularMediaGeral()); // média de todas as médias
        System.out.println("Maior Nota: " + turmaService.calcularMaiorNota());   // maior nota individual registrada
        System.out.println("Menor Nota: " + turmaService.calcularMenorNota());   // menor nota individual registrada
    }
}