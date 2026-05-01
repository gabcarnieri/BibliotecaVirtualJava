# 📚 Sistema Inteligente de Biblioteca Virtual

Um sistema de gerenciamento de biblioteca desenvolvido em **Java**, focado na aplicação prática de **Estruturas de Dados** e **Algoritmos Avançados**. O projeto evolui desde um catálogo simples até um motor de recomendações baseado no algoritmo de Dijkstra.

## 🚀 Funcionalidades e Estruturas Utilizadas

O sistema foi construído em etapas, integrando diferentes estruturas de dados para resolver problemas específicos de forma otimizada:

* **Catálogo Base (Listas Lineares):** Armazenamento e busca sequencial de livros.
* **Fila de Espera (Queue):** Gerenciamento de usuários aguardando disponibilidade de exemplares (Lógica FIFO).
* **Histórico de Navegação (Stack):** Registro de ações do usuário no menu, permitindo "desfazer" a última ação (Lógica LIFO).
* **Busca Otimizada (Árvore Binária de Busca - BST):** Organização alfabética dos títulos para reduzir a complexidade de tempo na pesquisa de livros.
* **Ordenação (Bubble Sort e Insertion Sort):** Algoritmos aplicados para listar livros ordenados por Título ou Ano de Publicação.
* **Sistema de Recomendações (Grafos):** Mapeamento de similaridade entre livros através de Listas de Adjacência.
* **Exploração de Relações (BFS e DFS):** Algoritmos de Busca em Largura e Profundidade para encontrar caminhos entre diferentes livros no grafo.
* **Recomendações Avançadas (Dijkstra):** Utilização de fila de prioridade para calcular a "menor distância" (grau de separação) entre livros, indicando as obras com maior afinidade temática.

## 🛠️ Arquitetura do Projeto

O código foi modularizado utilizando o padrão de camadas (Packages) para separar responsabilidades:
- `model`: Entidades de domínio (`Livro`).
- `estruturas`: Implementações puras de estruturas de dados.
- `algoritmos`: Lógicas de ordenação e travessia de grafos.
- `servicos`: Classe central (`BibliotecaVirtual`) que orquestra as estruturas.
- `app`: Interface com o usuário via Console (`SistemaBiblioteca`).

## ⚙️ Como Executar

1. Clone o repositório:
   ```bash
   git clone [https://github.com/gabcarnieri/BibliotecaVirtualJava](https://github.com/gabcarnieri/BibliotecaVirtualJava)
