package algoritmos;

import java.util.*;

public class BuscaGrafo {

    // 1. BFS - Busca em Largura (Usa Fila / Queue)
    public void bfs(Map<String, List<String>> grafo, String inicio, String destino) {
        if (!grafo.containsKey(inicio)) {
            System.out.println("O livro de origem '" + inicio + "' não existe no grafo.");
            return;
        }

        Set<String> visitados = new HashSet<>();
        Queue<String> fila = new LinkedList<>();

        fila.add(inicio);
        visitados.add(inicio);

        System.out.println("\n-> A iniciar BFS (Busca em Largura) de '" + inicio + "' até '" + destino + "'...");

        while (!fila.isEmpty()) {
            String atual = fila.poll(); // Tira o primeiro da fila
            System.out.println("   [BFS] A visitar livro: " + atual);

            if (atual.equalsIgnoreCase(destino)) {
                System.out.println("   [!] SUCESSO: O livro '" + destino + "' foi encontrado via BFS!");
                return;
            }

            // Adiciona todos os vizinhos não visitados à fila
            for (String vizinho : grafo.getOrDefault(atual, new ArrayList<>())) {
                if (!visitados.contains(vizinho)) {
                    visitados.add(vizinho);
                    fila.add(vizinho);
                }
            }
        }
        System.out.println("   [X] Falha: O livro '" + destino + "' não foi encontrado a partir de '" + inicio + "'.");
    }

    // 2. DFS - Busca em Profundidade (Usa Pilha de Execução / Recursão)
    public void dfs(Map<String, List<String>> grafo, String inicio, String destino) {
        if (!grafo.containsKey(inicio)) {
            System.out.println("O livro de origem '" + inicio + "' não existe no grafo.");
            return;
        }

        System.out.println("\n-> A iniciar DFS (Busca em Profundidade) de '" + inicio + "' até '" + destino + "'...");
        Set<String> visitados = new HashSet<>();
        boolean encontrado = dfsRecursivo(grafo, inicio, destino, visitados);

        if (!encontrado) {
            System.out.println("   [X] Falha: O livro '" + destino + "' não foi encontrado a partir de '" + inicio + "'.");
        }
    }

    private boolean dfsRecursivo(Map<String, List<String>> grafo, String atual, String destino, Set<String> visitados) {
        visitados.add(atual);
        System.out.println("   [DFS] A visitar livro: " + atual);

        if (atual.equalsIgnoreCase(destino)) {
            System.out.println("   [!] SUCESSO: O livro '" + destino + "' foi encontrado via DFS!");
            return true;
        }

        for (String vizinho : grafo.getOrDefault(atual, new ArrayList<>())) {
            if (!visitados.contains(vizinho)) {
                // Chama o método recursivamente, descendo o mais fundo possível
                if (dfsRecursivo(grafo, vizinho, destino, visitados)) {
                    return true;
                }
            }
        }
        return false;
    }
}