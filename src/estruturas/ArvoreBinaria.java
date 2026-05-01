package estruturas;

import model.Livro;
/**
 * Estrutura de Árvore Binária de Busca (BST) para otimização de pesquisas.
 * Organiza os livros do catálogo em ordem alfabética de título.
 * A busca na árvore possui complexidade de tempo reduzida em relação à busca linear,
 * e o método de busca imprime o percurso (nós visitados) no console (Semana 5).
 */
public class ArvoreBinaria {

    // Classe interna representando cada "Nó" da árvore
    private class No {
        Livro livro;
        No esquerda, direita;

        public No(Livro livro) {
            this.livro = livro;
            this.esquerda = null;
            this.direita = null;
        }
    }

    private No raiz;

    public ArvoreBinaria() {
        this.raiz = null;
    }

    // --- INSERÇÃO ---
    public void inserir(Livro livro) {
        raiz = inserirRecursivo(raiz, livro);
    }

    private No inserirRecursivo(No atual, Livro livro) {
        if (atual == null) {
            return new No(livro);
        }

        // Compara os títulos em ordem alfabética ignorando maiúsculas/minúsculas
        int comparacao = livro.getTitulo().compareToIgnoreCase(atual.livro.getTitulo());

        if (comparacao < 0) {
            // Vem antes no alfabeto -> vai para a esquerda
            atual.esquerda = inserirRecursivo(atual.esquerda, livro);
        } else if (comparacao > 0) {
            // Vem depois no alfabeto -> vai para a direita
            atual.direita = inserirRecursivo(atual.direita, livro);
        }

        return atual;
    }

    // --- BUSCA (Mostrando o Percurso) ---
    public Livro buscar(String titulo) {
        System.out.println("\n-> Iniciando busca na Árvore Binária por: '" + titulo + "'");
        return buscarRecursivo(raiz, titulo);
    }

    private Livro buscarRecursivo(No atual, String titulo) {
        if (atual == null) {
            System.out.println("   [X] Fim do caminho. Livro não encontrado na árvore.");
            return null;
        }

        System.out.println("   - Visitando nó: " + atual.livro.getTitulo());

        int comparacao = titulo.compareToIgnoreCase(atual.livro.getTitulo());

        if (comparacao == 0) {
            System.out.println("   [!] Encontrou! O livro está na biblioteca.");
            return atual.livro;
        } else if (comparacao < 0) {
            System.out.println("     (O título buscado vem ANTES alfabeticamente. Indo para a ESQUERDA...)");
            return buscarRecursivo(atual.esquerda, titulo);
        } else {
            System.out.println("     (O título buscado vem DEPOIS alfabeticamente. Indo para a DIREITA...)");
            return buscarRecursivo(atual.direita, titulo);
        }
    }
}