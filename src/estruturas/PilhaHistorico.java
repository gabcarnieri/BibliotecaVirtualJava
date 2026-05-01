package estruturas;

import java.util.LinkedList;

public class PilhaHistorico {
    // Usando LinkedList como base para a nossa Pilha
    private LinkedList<String> pilha = new LinkedList<>();

    // Adicionar ao histórico (Adiciona no topo/final)
    public void empilhar(String acao) {
        pilha.addLast(acao);
    }

    // Voltar/Desfazer ação (Remove do topo/final)
    public String desempilhar() {
        if (!pilha.isEmpty()) {
            String acaoDesfeita = pilha.removeLast();
            System.out.println("-> Desfazendo: " + acaoDesfeita);
            return acaoDesfeita;
        } else {
            System.out.println("-> Pilha vazia! Não há histórico para voltar.");
            return null;
        }
    }

    public void mostrarHistorico() {
        if (pilha.isEmpty()) {
            System.out.println("O histórico de ações está vazio.");
        } else {
            System.out.println("\n--- Histórico de Navegação ---");
            // Imprime de trás para frente (do mais recente para o mais antigo)
            for (int i = pilha.size() - 1; i >= 0; i--) {
                System.out.println((pilha.size() - i) + "º: " + pilha.get(i));
            }
        }
    }
}