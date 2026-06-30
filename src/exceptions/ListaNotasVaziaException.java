package exceptions;

// Exceção customizada para o caso em que a lista de notas está vazia ao tentar calcular a média
// Estende Exception (checked) — obriga o compilador a exigir tratamento explícito (try/catch ou throws)
// em toda a cadeia de chamadas, evitando que o caso seja ignorado silenciosamente
public class ListaNotasVaziaException extends Exception {

    // Recebe uma mensagem descritiva para facilitar o diagnóstico do erro em tempo de execução
    public ListaNotasVaziaException(String message) {
        super(message); // repassa a mensagem para a classe pai (Exception)
    }
}