package app;

import model.Livro;
import servicos.BibliotecaVirtual;
import java.util.Scanner;
/**
 * Classe principal de execução da aplicação (Main).
 * Fornece a interface via terminal (Console) para interação do usuário,
 * apresentando um menu evolutivo que contempla os requisitos das semanas 2 a 8.
 */
public class SistemaBiblioteca {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BibliotecaVirtual biblioteca = new BibliotecaVirtual();
        biblioteca.inicializarDados();
        int opcao = -1;

        do {
            System.out.println("\n====== BIBLIOTECA VIRTUAL ======");
            System.out.println("1 - Catálogo (Listar / Cadastrar / Buscar)");
            System.out.println("2 - Fila de espera e Histórico");
            System.out.println("3 - Recomendações por Grafo");
            System.out.println("4 - Busca na Árvore Binária");
            System.out.println("5 - Ordenação de Livros");
            System.out.println("6 - Busca no Grafo (BFS e DFS)");
            System.out.println("7 - Recomendações Avançadas (Dijkstra)");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine(); // Consumir a quebra de linha
            biblioteca.historico.empilhar("Acessou a opção " + opcao + " do menu principal");

            switch (opcao) {
                case 1:
                    int opcaoCatalogo = -1;
                    do {
                        System.out.println("\n--- SUBMENU CATÁLOGO ---");
                        System.out.println("1 - Cadastrar novo livro");
                        System.out.println("2 - Listar todos os livros");
                        System.out.println("3 - Buscar livro por título");
                        System.out.println("0 - Voltar ao Menu Principal");
                        System.out.print("Escolha uma opção: ");

                        opcaoCatalogo = scanner.nextInt();
                        scanner.nextLine(); // Consumir a quebra de linha

                        switch (opcaoCatalogo) {
                            case 1:
                                System.out.println("\n-- Cadastrando Livro --");
                                System.out.print("Título: ");
                                String titulo = scanner.nextLine();
                                System.out.print("Autor: ");
                                String autor = scanner.nextLine();
                                System.out.print("Ano de Publicação: ");
                                int ano = scanner.nextInt();
                                scanner.nextLine(); // Consumir a quebra de linha

                                Livro livro = new Livro(titulo, autor, ano);
                                biblioteca.cadastrarLivro(livro);
                                break;
                            case 2:
                                biblioteca.listarLivros();
                                break;
                            case 3:
                                System.out.print("\nDigite o título para busca: ");
                                String busca = scanner.nextLine();
                                biblioteca.buscarLivro(busca);
                                break;
                            case 0:
                                System.out.println("Voltando ao Menu Principal...");
                                break;
                            default:
                                System.out.println("Opção inválida no catálogo!");
                        }
                    } while (opcaoCatalogo != 0);
                    break;

                case 2:
                    int opcaoFila = -1;
                    do {
                        System.out.println("\n--- SUBMENU FILA E HISTÓRICO ---");
                        System.out.println("1 - Entrar na Fila de Espera");
                        System.out.println("2 - Atender o primeiro da Fila");
                        System.out.println("3 - Mostrar Fila atual");
                        System.out.println("4 - Mostrar Histórico de Ações");
                        System.out.println("5 - Desfazer última ação (Voltar)");
                        System.out.println("0 - Voltar ao Menu Principal");
                        System.out.print("Escolha uma opção: ");

                        opcaoFila = scanner.nextInt();
                        scanner.nextLine();

                        switch (opcaoFila) {
                            case 1:
                                System.out.print("Digite o nome do usuário: ");
                                String nome = scanner.nextLine();
                                biblioteca.fila.enfileirar(nome);
                                biblioteca.historico.empilhar("Adicionou " + nome + " na fila");
                                break;
                            case 2:
                                biblioteca.fila.desenfileirar();
                                biblioteca.historico.empilhar("Atendeu usuário da fila");
                                break;
                            case 3:
                                biblioteca.fila.mostrarFila();
                                break;
                            case 4:
                                biblioteca.historico.mostrarHistorico();
                                break;
                            case 5:
                                biblioteca.historico.desempilhar();
                                break;
                            case 0:
                                System.out.println("Voltando...");
                                break;
                            default:
                                System.out.println("Opção inválida!");
                        }
                    } while (opcaoFila != 0);
                    break;

                case 3:
                    int opcaoGrafo = -1;
                    do {
                        System.out.println("\n--- SUBMENU RECOMENDAÇÕES (GRAFO) ---");
                        System.out.println("1 - Adicionar relação entre dois livros");
                        System.out.println("2 - Ver recomendações para um livro");
                        System.out.println("3 - Mostrar todas as relações do sistema");
                        System.out.println("0 - Voltar ao Menu Principal");
                        System.out.print("Escolha uma opção: ");

                        opcaoGrafo = scanner.nextInt();
                        scanner.nextLine();

                        switch (opcaoGrafo) {
                            case 1:
                                System.out.print("Digite o título do 1º livro: ");
                                String livro1 = scanner.nextLine();
                                System.out.print("Digite o título do 2º livro: ");
                                String livro2 = scanner.nextLine();
                                biblioteca.grafo.adicionarRelacao(livro1, livro2);
                                System.out.println("Relação criada com sucesso!");
                                biblioteca.historico.empilhar("Criou relação no grafo entre " + livro1 + " e " + livro2);
                                break;
                            case 2:
                                System.out.print("Digite o título do livro que leu: ");
                                String livroRec = scanner.nextLine();
                                biblioteca.grafo.recomendar(livroRec);
                                biblioteca.historico.empilhar("Visualizou recomendações para " + livroRec);
                                break;
                            case 3:
                                biblioteca.grafo.mostrarGrafo();
                                break;
                            case 0:
                                System.out.println("A voltar ao Menu Principal...");
                                break;
                            default:
                                System.out.println("Opção inválida!");
                        }
                    } while (opcaoGrafo != 0);
                    break;

                case 4:
                    System.out.println("\n--- BUSCA INTELIGENTE (ÁRVORE BINÁRIA) ---");
                    System.out.print("Digite o título do livro que deseja buscar: ");
                    String tituloBusca = scanner.nextLine();

                    biblioteca.arvore.buscar(tituloBusca);
                    biblioteca.historico.empilhar("Realizou busca na árvore por: " + tituloBusca);
                    break;

                case 5:
                    int opOrdenacao = -1;
                    do {
                        System.out.println("\n--- SUBMENU ORDENAÇÃO ---");
                        System.out.println("1 - Ordenar por Título (usando Bubble Sort)");
                        System.out.println("2 - Ordenar por Ano (usando Insertion Sort)");
                        System.out.println("0 - Voltar ao Menu Principal");
                        System.out.print("Escolha uma opção: ");

                        opOrdenacao = scanner.nextInt();
                        scanner.nextLine();

                        switch (opOrdenacao) {
                            case 1:
                                biblioteca.ordenarEImprimirPorTitulo();
                                biblioteca.historico.empilhar("Ordenou livros por Título");
                                break;
                            case 2:
                                biblioteca.ordenarEImprimirPorAno();
                                biblioteca.historico.empilhar("Ordenou livros por Ano");
                                break;
                            case 0:
                                System.out.println("Voltando...");
                                break;
                            default:
                                System.out.println("Opção inválida!");
                        }
                    } while (opOrdenacao != 0);
                    break;

                case 6:
                    System.out.println("\n--- BUSCA NO GRAFO (BFS e DFS) ---");
                    System.out.print("Digite o livro de ORIGEM (onde começar): ");
                    String origem = scanner.nextLine();
                    System.out.print("Digite o livro de DESTINO (o que quer achar): ");
                    String destinoBusca = scanner.nextLine();

                    System.out.println("\nEscolha o método de busca:");
                    System.out.println("1 - BFS (Largura - Nível por nível)");
                    System.out.println("2 - DFS (Profundidade - Explora até ao fundo)");
                    System.out.print("Opção: ");
                    int tipoBusca = scanner.nextInt();
                    scanner.nextLine(); // consumir quebra de linha

                    if (tipoBusca == 1) {
                        biblioteca.buscadorGrafo.bfs(biblioteca.grafo.getAdjacencias(), origem, destinoBusca);
                        biblioteca.historico.empilhar("Pesquisou por BFS de " + origem + " para " + destinoBusca);
                    } else if (tipoBusca == 2) {
                        biblioteca.buscadorGrafo.dfs(biblioteca.grafo.getAdjacencias(), origem, destinoBusca);
                        biblioteca.historico.empilhar("Pesquisou por DFS de " + origem + " para " + destinoBusca);
                    } else {
                        System.out.println("Opção inválida!");
                    }
                    break;

                case 7:
                    System.out.println("\n--- RECOMENDAÇÕES AVANÇADAS (DIJKSTRA) ---");
                    System.out.print("Digite o título do livro base para receber recomendações: ");
                    String livroDijkstra = scanner.nextLine();

                    biblioteca.dijkstra.recomendarMaisProximos(biblioteca.grafo.getAdjacencias(), livroDijkstra);
                    biblioteca.historico.empilhar("Gerou recomendações avançadas para: " + livroDijkstra);
                    break;

                case 0:
                    System.out.println("\nSaindo do sistema... Até logo!");
                    break;

                default:
                    System.out.println("\nOpção inválida! Tente novamente.");
            }
        } while (opcao != 0);

        scanner.close();
    }
}