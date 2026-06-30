package entities;

// Interface que define o contrato de avaliação para qualquer tipo de aluno
// Segue a convenção Java de nomear interfaces pelo comportamento/capacidade (Avaliavel, Comparable, Serializable)
// Garante que toda classe que a implemente possua o método determinarSituacao(),
// permitindo o uso de polimorfismo (ex: List<Aluno> chamando determinarSituacao() sem conhecer o tipo concreto)
public interface Avaliavel {
    String determinarSituacao(); // contrato: retorna "Aprovado" ou "Reprovado" conforme critério de cada subclasse
}