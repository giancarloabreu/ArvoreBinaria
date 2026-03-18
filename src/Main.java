import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class Main {

    static class No {
        int valor;
        No esquerda;
        No direita;

        No(int valor) {
            this.valor = valor;
            esquerda = null;
            direita = null;
        }
    }

    static class ArvoreBinaria {
        No raiz;

        public void inserir(int valor) {
            No novo = new No(valor);

            if (raiz == null) {
                raiz = novo;
                return;
            }

            No atual = raiz;

            while (true) {
                if (valor < atual.valor) {
                    if (atual.esquerda == null) {
                        atual.esquerda = novo;
                        return;
                    }
                    atual = atual.esquerda;
                } else if (valor > atual.valor) {
                    if (atual.direita == null) {
                        atual.direita = novo;
                        return;
                    }
                    atual = atual.direita;
                } else {
                    System.out.println("Valor repetido, nao inserido.");
                    return;
                }
            }
        }

        public boolean buscar(int valor) {
            No atual = raiz;

            while (atual != null) {
                if (valor == atual.valor) {
                    return true;
                } else if (valor < atual.valor) {
                    atual = atual.esquerda;
                } else {
                    atual = atual.direita;
                }
            }

            return false;
        }

        public int alturaIterativa() {
            if (raiz == null) {
                return 0;
            }

            Queue<No> fila = new LinkedList<>();
            fila.add(raiz);
            int altura = 0;

            while (!fila.isEmpty()) {
                int tamanhoNivel = fila.size();

                for (int i = 0; i < tamanhoNivel; i++) {
                    No atual = fila.poll();

                    if (atual.esquerda != null) {
                        fila.add(atual.esquerda);
                    }

                    if (atual.direita != null) {
                        fila.add(atual.direita);
                    }
                }

                altura++;
            }

            return altura;
        }

        public void preOrdem(No no) {
            if (no != null) {
                System.out.print(no.valor + " ");
                preOrdem(no.esquerda);
                preOrdem(no.direita);
            }
        }

        public void inOrdem(No no) {
            if (no != null) {
                inOrdem(no.esquerda);
                System.out.print(no.valor + " ");
                inOrdem(no.direita);
            }
        }

        public void posOrdem(No no) {
            if (no != null) {
                posOrdem(no.esquerda);
                posOrdem(no.direita);
                System.out.print(no.valor + " ");
            }
        }

        public void bfs() {
            if (raiz == null) {
                System.out.println("Arvore vazia.");
                return;
            }

            Queue<No> fila = new LinkedList<>();
            fila.add(raiz);

            while (!fila.isEmpty()) {
                No atual = fila.poll();
                System.out.print(atual.valor + " ");

                if (atual.esquerda != null) {
                    fila.add(atual.esquerda);
                }

                if (atual.direita != null) {
                    fila.add(atual.direita);
                }
            }

            System.out.println();
        }

        public void dfs() {
            if (raiz == null) {
                System.out.println("Arvore vazia.");
                return;
            }

            Stack<No> pilha = new Stack<>();
            pilha.push(raiz);

            while (!pilha.isEmpty()) {
                No atual = pilha.pop();
                System.out.print(atual.valor + " ");

                if (atual.direita != null) {
                    pilha.push(atual.direita);
                }

                if (atual.esquerda != null) {
                    pilha.push(atual.esquerda);
                }
            }

            System.out.println();
        }

        public void mostrarArvore() {
            mostrarArvore(raiz, 0);
        }

        private void mostrarArvore(No no, int nivel) {
            if (no != null) {
                mostrarArvore(no.direita, nivel + 1);

                for (int i = 0; i < nivel; i++) {
                    System.out.print("   ");
                }
                System.out.println(no.valor);

                mostrarArvore(no.esquerda, nivel + 1);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArvoreBinaria arvore = new ArvoreBinaria();
        int opcao;

        System.out.print("Digite a quantidade de nos da arvore: ");
        int quantidade = sc.nextInt();

        for (int i = 0; i < quantidade; i++) {
            System.out.print("Digite um valor: ");
            int valor = sc.nextInt();
            arvore.inserir(valor);
        }

        do {
            System.out.println("\n1. Inserir valor");
            System.out.println("2. Buscar valor");
            System.out.println("3. Mostrar Pre-ordem");
            System.out.println("4. Mostrar Intraordem");
            System.out.println("5. Mostrar Pos-ordem");
            System.out.println("6. Mostrar BFS (por altura)");
            System.out.println("7. Mostrar DFS (profundidade)");
            System.out.println("8. Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o valor para inserir: ");
                    int novo = sc.nextInt();
                    arvore.inserir(novo);
                    break;

                case 2:
                    System.out.print("Digite o valor para buscar: ");
                    int busca = sc.nextInt();
                    if (arvore.buscar(busca)) {
                        System.out.println("Valor encontrado.");
                    } else {
                        System.out.println("Valor nao encontrado.");
                    }
                    break;

                case 3:
                    System.out.print("Pre-ordem: ");
                    arvore.preOrdem(arvore.raiz);
                    System.out.println();
                    break;

                case 4:
                    System.out.print("Intraordem: ");
                    arvore.inOrdem(arvore.raiz);
                    System.out.println();
                    break;

                case 5:
                    System.out.print("Pos-ordem: ");
                    arvore.posOrdem(arvore.raiz);
                    System.out.println();
                    break;

                case 6:
                    System.out.print("BFS: ");
                    arvore.bfs();
                    break;

                case 7:
                    System.out.print("DFS: ");
                    arvore.dfs();
                    break;

                case 8:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opcao invalida.");
            }

        } while (opcao != 8);

        System.out.println("\nArvore final:");
        arvore.mostrarArvore();

        System.out.println("Altura da arvore: " + arvore.alturaIterativa());

        sc.close();
    }
}