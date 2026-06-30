package entities;

import java.util.List;

// Subclasse concreta que representa um aluno do Ensino Médio
// Herda atributos e métodos comuns de Aluno, e implementa determinarSituacao() com critério próprio
// Seguindo o Open/Closed Principle: a arquitetura está aberta para novas subclasses
// (AlunoFundamental, AlunoUniversitario) sem precisar modificar o código existente
public class AlunoMedio extends Aluno {

    public AlunoMedio() {
    }

    // Construtor que repassa nome e notas para a superclasse via super()
    public AlunoMedio(String nome, List<Double> notas) {
        super(nome, notas);
    }

    // Implementação do contrato definido na interface Avaliavel
    // Critério de aprovação do Ensino Médio: média mínima 6.0
    // Usa operador ternário para retorno compacto e legível
    @Override
    public String determinarSituacao() {
        return getMedia() >= 6.0 ? "Aprovado" : "Reprovado";
    }
}