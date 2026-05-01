package algoritmos;

import model.Livro;
import java.util.List;

public class Ordenacao {

    // Algoritmo 1: Bubble Sort (Ordena por Título alfabeticamente)
    public void bubbleSortPorTitulo(List<Livro> livros) {
        int n = livros.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                // Compara os títulos ignorando maiúsculas e minúsculas
                if (livros.get(j).getTitulo().compareToIgnoreCase(livros.get(j + 1).getTitulo()) > 0) {
                    // Faz a troca (swap)
                    Livro temp = livros.get(j);
                    livros.set(j, livros.get(j + 1));
                    livros.set(j + 1, temp);
                }
            }
        }
    }

    // Algoritmo 2: Insertion Sort (Ordena por Ano de Publicação crescente)
    public void insertionSortPorAno(List<Livro> livros) {
        int n = livros.size();
        for (int i = 1; i < n; ++i) {
            Livro key = livros.get(i);
            int j = i - 1;

            // Move os elementos que são maiores que a "key" uma posição para frente
            while (j >= 0 && livros.get(j).getAnoPublicacao() > key.getAnoPublicacao()) {
                livros.set(j + 1, livros.get(j));
                j = j - 1;
            }
            livros.set(j + 1, key);
        }
    }

    // Método auxiliar para imprimir a lista de forma organizada
    public void imprimirLista(List<Livro> livros) {
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro para exibir.");
            return;
        }
        for (Livro l : livros) {
            System.out.println(" - " + l.getTitulo() + " (Ano: " + l.getAnoPublicacao() + ")");
        }
    }
}