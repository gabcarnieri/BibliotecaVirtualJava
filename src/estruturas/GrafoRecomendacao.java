package estruturas;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GrafoRecomendacao {
    // Lista de adjacência: Mapeia o título do livro para uma lista de livros relacionados
    private Map<String, List<String>> adjacencias;

    public GrafoRecomendacao() {
        this.adjacencias = new HashMap<>();
    }

    // Adiciona um livro (vértice) ao grafo, se ainda não existir
    public void adicionarLivro(String titulo) {
        adjacencias.putIfAbsent(titulo, new ArrayList<>());
    }

    // Cria uma relação bidirecional (aresta) entre dois livros
    public void adicionarRelacao(String titulo1, String titulo2) {
        // Garante que ambos existem no grafo
        adicionarLivro(titulo1);
        adicionarLivro(titulo2);

        // Adiciona a relação de ida e volta (Grafo Não Direcionado)
        if (!adjacencias.get(titulo1).contains(titulo2)) {
            adjacencias.get(titulo1).add(titulo2);
        }
        if (!adjacencias.get(titulo2).contains(titulo1)) {
            adjacencias.get(titulo2).add(titulo1);
        }
    }

    // Retorna as recomendações de um livro específico
    public void recomendar(String titulo) {
        if (adjacencias.containsKey(titulo) && !adjacencias.get(titulo).isEmpty()) {
            System.out.println("-> Se gostou de '" + titulo + "', também pode gostar de:");
            for (String relacionado : adjacencias.get(titulo)) {
                System.out.println("   - " + relacionado);
            }
        } else {
            System.out.println("-> Ainda não temos recomendações para o livro '" + titulo + "'.");
        }
    }

    // Método para imprimir todas as relações (ajuda bastante nos testes)
    public void mostrarGrafo() {
        if (adjacencias.isEmpty()) {
            System.out.println("O grafo de recomendações está vazio.");
            return;
        }
        System.out.println("\n--- Grafo de Recomendações ---");
        for (String livro : adjacencias.keySet()) {
            System.out.println(livro + " relaciona-se com -> " + adjacencias.get(livro));
        }
    }

    public Map<String, List<String>> getAdjacencias() {
        return adjacencias;
    }
}