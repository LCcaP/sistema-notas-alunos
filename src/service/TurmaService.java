package service;

import entities.Aluno;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

// Serviço responsável por gerenciar a turma como um todo (SRP)
// Mantém a lista de alunos cadastrados e realiza os cálculos agregados da turma
// Não conhece o AlunoService — recebe objetos Aluno prontos via adicionarAluno()
public class TurmaService {

    // Lista interna de alunos — inicializada vazia e preenchida conforme cadastros ocorrem
    List<Aluno> listagemTurma = new ArrayList<>();

    public TurmaService() {
    }

    // Adiciona um aluno já cadastrado (com média calculada) à lista da turma
    public void adicionarAluno(Aluno aluno) {
        listagemTurma.add(aluno);
    }

    // Calcula a média geral da turma: soma das médias individuais dividida pelo total de alunos
    public double calcularMediaGeral() {
        double soma = 0;
        for (Aluno a : listagemTurma) {
            soma += a.getMedia();
        }
        return soma / listagemTurma.size();
    }

    // Retorna a maior nota registrada entre todas as notas de todos os alunos
    // Inicializa com 0 — qualquer nota real será maior ou igual
    public double calcularMaiorNota() {
        double maiorNota = 0;
        for (Aluno a : listagemTurma) {
            for (Double d : a.getNotas()) {
                if (d > maiorNota) {
                    maiorNota = d;
                }
            }
        }
        return maiorNota;
    }

    // Retorna a menor nota registrada entre todas as notas de todos os alunos
    // Inicializa com a primeira nota real para evitar comparação incorreta com 0
    public double calcularMenorNota() {
        double menorNota = listagemTurma.getFirst().getNotas().getFirst();
        for (Aluno a : listagemTurma) {
            for (Double d : a.getNotas()) {
                if (d < menorNota) {
                    menorNota = d;
                }
            }
        }
        return menorNota;
    }

    // Exibe a listagem de alunos ordenada por média (crescente)
    // Usa Comparator.comparingDouble com method reference para ordenação limpa e idiomática
    // Chama determinarSituacao() polimorficamente — cada subclasse retorna seu próprio resultado
    public void listagemOrdenada() {
        listagemTurma.sort(Comparator.comparingDouble(Aluno::getMedia));
        for (Aluno a : listagemTurma) {
            System.out.println("Aluno: " + a.getNome() + " | Média: " + a.getMedia() + " | Situação: " + a.determinarSituacao());
        }
    }
}