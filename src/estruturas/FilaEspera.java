package estruturas;

import java.util.LinkedList;

public class FilaEspera {
    // Usando LinkedList como base para a nossa Fila
    private LinkedList<String> fila = new LinkedList<>();

    // Entrar na fila (Adiciona no final)
    public void enfileirar(String nomeUsuario) {
        fila.addLast(nomeUsuario);
        System.out.println("-> Usuário '" + nomeUsuario + "' entrou na fila de espera.");
    }

    // Sair da fila (Remove do início)
    public String desenfileirar() {
        if (!fila.isEmpty()) {
            String usuarioAtendido = fila.removeFirst();
            System.out.println("-> Usuário '" + usuarioAtendido + "' foi atendido e saiu da fila.");
            return usuarioAtendido;
        } else {
            System.out.println("-> Fila vazia! Não há ninguém aguardando.");
            return null;
        }
    }

    public void mostrarFila() {
        if (fila.isEmpty()) {
            System.out.println("A fila de espera atual está vazia.");
        } else {
            System.out.println("Fila de espera atual: " + fila);
        }
    }
}