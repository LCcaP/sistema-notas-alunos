package entities;

import exceptions.ListaNotasVaziaException;

import java.util.List;

// Classe abstrata que representa um Aluno genérico
// Implementa a interface Avaliavel, assumindo o contrato de determinarSituacao()
// Não pode ser instanciada diretamente — serve como base para subclasses por nível de ensino
public abstract class Aluno implements Avaliavel {

    // Atributos comuns a qualquer tipo de aluno
    private String nome;
    private List<Double> nota;
    private Double media; // calculada pelo método calculoMediaIndividual(), não informada externamente

    public Aluno() {
    }

    // Construtor alternativo para inicialização com nome e notas
    // Média não é recebida como parâmetro para evitar inconsistência de dados
    public Aluno(String nome, List<Double> notas) {
        this.nome = nome;
        this.nota = notas;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Double> getNotas() {
        return nota;
    }

    public void setNotas(List<Double> notas) {
        this.nota = notas;
    }

    public Double getMedia() {
        return media;
    }

    public void setMedia(Double media) {
        this.media = media;
    }

    // Método abstrato — cada subclasse define seu próprio critério de aprovação (polimorfismo)
    // Obriga toda subclasse futura (AlunoFundamental, AlunoUniversitario, etc.) a implementar
    @Override
    public abstract String determinarSituacao();

    // Cálculo de média é igual para todos os níveis de ensino — implementado aqui para evitar repetição (DRY)
    // Lança exceção checked caso a lista de notas esteja vazia, forçando tratamento explícito pelo chamador
    public void calculoMediaIndividual() throws ListaNotasVaziaException {
        if (nota.isEmpty()) {
            throw new ListaNotasVaziaException("A lista de notas não pode estar vazia.");
        }
        double somaNota = 0;
        for (Double n : nota) {
            somaNota += n;
        }
        this.media = somaNota / nota.size();
    }
}