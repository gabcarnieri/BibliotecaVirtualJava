package algoritmos;

import java.util.*;
/**
 * Implementação do Algoritmo de Dijkstra para o Sistema de Recomendações.
 * Avalia o menor caminho (grau de proximidade) entre um livro de origem e os demais
 * no grafo, utilizando uma Fila de Prioridade (PriorityQueue) para otimização.
 * Representa a etapa final da evolução (Semana 8).
 */
public class Dijkstra {

    // Classe auxiliar para a Fila de Prioridade (essencial no Dijkstra)
    private class NoDistancia implements Comparable<NoDistancia> {
        String nomeLivro;
        int distancia;

        public NoDistancia(String nomeLivro, int distancia) {
            this.nomeLivro = nomeLivro;
            this.distancia = distancia;
        }

        @Override
        public int compareTo(NoDistancia outro) {
            return Integer.compare(this.distancia, outro.distancia);
        }
    }

    public void recomendarMaisProximos(Map<String, List<String>> grafo, String origem) {
        if (!grafo.containsKey(origem)) {
            System.out.println("O livro '" + origem + "' não está no nosso sistema de relações.");
            return;
        }

        // Tabela para guardar as distâncias mais curtas conhecidas até cada livro
        Map<String, Integer> distancias = new HashMap<>();
        for (String vertice : grafo.keySet()) {
            distancias.put(vertice, Integer.MAX_VALUE); // Inicializa tudo com "infinito"
        }
        distancias.put(origem, 0); // A distância do livro para ele mesmo é 0

        // Fila de prioridade para avaliar sempre o caminho mais curto primeiro
        PriorityQueue<NoDistancia> fila = new PriorityQueue<>();
        fila.add(new NoDistancia(origem, 0));

        Set<String> visitados = new HashSet<>();

        System.out.println("\n-> A calcular as recomendações mais próximas de '" + origem + "' (Dijkstra)...");

        // O coração do Algoritmo de Dijkstra
        while (!fila.isEmpty()) {
            NoDistancia atual = fila.poll();
            String u = atual.nomeLivro;

            if (visitados.contains(u)) continue;
            visitados.add(u);

            // Para cada vizinho do livro atual
            for (String vizinho : grafo.getOrDefault(u, new ArrayList<>())) {
                if (!visitados.contains(vizinho)) {
                    // Distância direta é 1 pulo (1 grau de separação)
                    int novaDistancia = distancias.get(u) + 1;

                    // Se encontrou um caminho mais curto, atualiza a tabela (Relaxamento)
                    if (novaDistancia < distancias.get(vizinho)) {
                        distancias.put(vizinho, novaDistancia);
                        fila.add(new NoDistancia(vizinho, novaDistancia));
                    }
                }
            }
        }

        // Exibir os resultados de forma ordenada (do mais próximo ao mais distante)
        System.out.println("\n--- Top 2 Livros Recomendados (Por Grau de Proximidade) ---");
        boolean achouAlgum = false;
        int contador = 0; // NOSSO NOVO CONTADOR

        List<Map.Entry<String, Integer>> resultados = new ArrayList<>(distancias.entrySet());
        resultados.sort(Map.Entry.comparingByValue()); // Ordena pelas distâncias menores

        for (Map.Entry<String, Integer> entrada : resultados) {
            // Ignorar o próprio livro de origem e livros inalcançáveis (infinito)
            if (!entrada.getKey().equals(origem) && entrada.getValue() != Integer.MAX_VALUE) {
                System.out.println(" - " + entrada.getKey() + " (Distância: " + entrada.getValue() + " nível/níveis)");
                achouAlgum = true;
                contador++; // Aumenta o contador

                // Se já recomendou 2 livros, interrompe o laço de repetição
                if (contador == 2) {
                    break;
                }
            }
        }

        if (!achouAlgum) {
            System.out.println("Nenhum livro ligado foi encontrado para recomendar.");
        }
    }
}