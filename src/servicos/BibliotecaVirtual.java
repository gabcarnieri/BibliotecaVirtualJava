package servicos;

import estruturas.FilaEspera;     // NOVO IMPORT
import estruturas.PilhaHistorico; // NOVO IMPORT
import estruturas.GrafoRecomendacao; // 1. NOVO IMPORT
import model.Livro;
import estruturas.ArvoreBinaria;
import algoritmos.Ordenacao;
import algoritmos.BuscaGrafo;
import algoritmos.Dijkstra;
import java.util.ArrayList;
import java.util.List;
/**
 * Classe de Serviço (Facade) que centraliza e gerencia todas as estruturas de dados.
 * Atua como o "cérebro" do sistema, integrando o Catálogo (Lista), Fila de Espera,
 * Histórico (Pilha), Árvore de Busca, Grafo de Recomendações e os Algoritmos.
 * Contém também o método de injeção de dados simulados (Mock Data) para testes.
 */
public class BibliotecaVirtual {
    //ATRIBUTOS
    private List<Livro> catalogo;
    public FilaEspera fila;
    public PilhaHistorico historico;
    public GrafoRecomendacao grafo; // 2.
    public ArvoreBinaria arvore;
    public Ordenacao ordenacao;
    public BuscaGrafo buscadorGrafo;
    public Dijkstra dijkstra;
    //CONSTRUTOR
    public BibliotecaVirtual() {
        this.catalogo = new ArrayList<>();
        this.fila = new FilaEspera();
        this.historico = new PilhaHistorico();
        this.grafo = new GrafoRecomendacao();
        this.arvore = new ArvoreBinaria();
        this.ordenacao = new Ordenacao();
        this.buscadorGrafo = new BuscaGrafo();
        this.dijkstra = new Dijkstra();
    }

    // Método que o SistemaBiblioteca está tentando chamar
    public void cadastrarLivro(Livro livro) {
        catalogo.add(livro);
        arvore.inserir(livro); // A MÁGICA ACONTECE AQUI
        System.out.println("Sucesso! O livro '" + livro.getTitulo() + "' foi adicionado ao Catálogo e à Árvore.");
    }

    // (Opcional) Já podemos deixar um método pronto para listar os livros depois
    public void listarLivros() {
        if (catalogo.isEmpty()) {
            System.out.println("O catálogo está vazio.");
        } else {
            System.out.println("\n--- Catálogo de Livros ---");
            for (Livro l : catalogo) {
                System.out.println("- " + l.getTitulo() + " (" + l.getAnoPublicacao() + ")");
            }
        }
    }
    // Método simples de busca linear para a Semana 2
    public void buscarLivro(String tituloBusca) {
        boolean encontrado = false;

        for (Livro l : catalogo) {
            // equalsIgnoreCase ignora letras maiúsculas e minúsculas na busca
            if (l.getTitulo().equalsIgnoreCase(tituloBusca)) {
                System.out.println("-> Livro encontrado: " + l.getTitulo() + " (Ano: " + l.getAnoPublicacao() + ")");
                encontrado = true;
                break; // Achou o livro, para o laço de repetição
            }
        }

        if (!encontrado) {
            System.out.println("-> Nenhum livro encontrado com o título: " + tituloBusca);
        }
    }

    public void ordenarEImprimirPorTitulo() {
        // Cria uma cópia da lista original
        List<Livro> copia = new ArrayList<>(catalogo);
        ordenacao.bubbleSortPorTitulo(copia);
        System.out.println("\n--- Livros Ordenados por Título (Bubble Sort) ---");
        ordenacao.imprimirLista(copia);
    }

    public void ordenarEImprimirPorAno() {
        // Cria uma cópia da lista original
        List<Livro> copia = new ArrayList<>(catalogo);
        ordenacao.insertionSortPorAno(copia);
        System.out.println("\n--- Livros Ordenados por Ano (Insertion Sort) ---");
        ordenacao.imprimirLista(copia);
    }

    // Método para não ter que digitar tudo toda vez que der PLAY
    public void inicializarDados() {
        // 1. Criando alguns livros
        Livro l1 = new Livro("O Senhor dos Aneis", "J.R.R. Tolkien", 1954);
        Livro l2 = new Livro("Harry Potter", "J.K. Rowling", 1997);
        Livro l3 = new Livro("Dom Casmurro", "Machado de Assis", 1899);
        Livro l4 = new Livro("O Hobbit", "J.R.R. Tolkien", 1937);
        Livro l5 = new Livro("1984", "George Orwell", 1949);

        // 2. Cadastrando (isso já alimenta a Lista e a Árvore Binária automaticamente)
        this.cadastrarLivro(l1);
        this.cadastrarLivro(l2);
        this.cadastrarLivro(l3);
        this.cadastrarLivro(l4);
        this.cadastrarLivro(l5);

        // 3. Criando algumas relações no Grafo para testar Recomendações e BFS/DFS
        this.grafo.adicionarRelacao("O Senhor dos Aneis", "O Hobbit");
        this.grafo.adicionarRelacao("O Senhor dos Aneis", "Harry Potter");
        this.grafo.adicionarRelacao("1984", "Dom Casmurro");
        this.grafo.adicionarRelacao("Dom Casmurro", "O Senhor dos Aneis");

        System.out.println("\n>>> [SISTEMA] Dados iniciais carregados com sucesso! <<<");
    }
}