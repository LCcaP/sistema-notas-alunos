package service;

import entities.Aluno;
import entities.AlunoMedio;
import exceptions.ListaNotasVaziaException;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Serviço responsável pelo cadastro individual de um aluno (SRP)
// Não conhece a TurmaService — apenas retorna o objeto Aluno pronto para quem o chamar
public class AlunoService {

    Scanner sc = new Scanner(System.in);

    // Coleta nome e notas, calcula a média e retorna um objeto Aluno pronto
    // Instancia AlunoMedio — referência polimórfica do tipo Aluno (Open/Closed: basta trocar AlunoMedio
    // por outra subclasse aqui para suportar outros níveis de ensino sem alterar o restante do código)
    public Aluno cadastrar() {

        Aluno aluno = new AlunoMedio();

        System.out.print("Informe o nome do aluno: ");
        String nome = sc.nextLine();
        aluno.setNome(nome);

        List<Double> notasAluno = coletarNotas();
        aluno.setNotas(notasAluno);

        // Calcula a média após coletar as notas
        // A exceção ListaNotasVaziaException é tratada aqui como segurança extra,
        // embora o coletarNotas() já garanta que a lista nunca chegue vazia
        try {
            aluno.calculoMediaIndividual();
        } catch (ListaNotasVaziaException e) {
            System.out.println(e.getMessage());
        }
        return aluno;
    }

    // Coleta e valida a lista de notas do aluno
    // Usa Integer/Double.parseInt para evitar o problema de buffer do Scanner (sc.nextLine() em tudo)
    // O while garante que o usuário informe ao menos 1 nota antes de prosseguir
    public List<Double> coletarNotas() {

        List<Double> notasAluno = new ArrayList<>();

        boolean verificacao = false;
        while (!verificacao) {
            System.out.print("Informe quantas notas vão compor a média: ");
            int quantidadeNotas = Integer.parseInt(sc.nextLine());

            // Validação: só aceita quantidade maior que zero
            if (quantidadeNotas > 0) {
                verificacao = true;
            }

            for (int i = 0; i < quantidadeNotas; i++) {
                System.out.print("Informe a " + (i + 1) + "ª nota: ");
                double nota = Double.parseDouble(sc.nextLine());
                notasAluno.add(nota);
            }
        }
        return notasAluno;
    }
}