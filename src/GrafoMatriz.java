import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class GrafoMatriz {
    private static final int MAX = 5;
    private int[][] matrizAdj;


    public GrafoMatriz() {
        matrizAdj = new int[MAX][MAX];
    }

    public void inserirAresta(int v1, int v2) {
        // Validação 1: Vértices dentro do limite
        if (v1 < 0 || v1 >= MAX || v2 < 0 || v2 >= MAX) {
            System.out.println("Erro: Vértice inválido!");
            return;
        }

        // Validação 2: Impedir Self-Loop (Aresta para o mesmo vértice)
        if (v1 == v2) {
            System.out.println("Aviso: Não é permitido self-loop (aresta para o mesmo vértice) em grafos simples.");
            return;
        }

        // Validação 3: Impedir Aresta Duplicada (Verifica se já existe)
        if (matrizAdj[v1][v2] == 1) {
            System.out.println("Aviso: A aresta entre " + v1 + " e " + v2 + " já existe no grafo.");
            return;
        }

        // Insere a aresta
        matrizAdj[v1][v2] = 1;
        matrizAdj[v2][v1] = 1; // Para grafo não-direcionado
        System.out.println("Aresta entre " + v1 + " e " + v2 + " inserida com sucesso.");
    }

    public void removerAresta(int v1, int v2) {
        if (v1 >= 0 && v1 < MAX && v2 >= 0 && v2 < MAX) {
            if (matrizAdj[v1][v2] == 0) {
                System.out.println("Aviso: A aresta entre " + v1 + " e " + v2 + " não existe para ser removida.");
                return;
            }
            // Remove a aresta, definindo o valor como 0
            matrizAdj[v1][v2] = 0;
            matrizAdj[v2][v1] = 0;
            System.out.println("Aresta entre " + v1 + " e " + v2 + " removida.");
        } else {
            System.out.println("Erro: Vértice inválido!");
        }
    }

    public int calcularGrau(int v) {
        if (v < 0 || v >= MAX) {
            System.out.println("Erro: Vértice inválido para calcular grau.");
            return -1;
        }

        int grau = 0;
        // Soma os 1s na linha do vértice 'v'
        for (int j = 0; j < MAX; j++) {
            grau += matrizAdj[v][j];
        }
        return grau;
    }

    public List<Integer> listarVerticesComArestas() {
        List<Integer> verticesComArestas = new ArrayList<>();

        for (int i = 0; i < MAX; i++) {
            boolean temAresta = false;
            // Verifica se a linha tem pelo menos um 1
            for (int j = 0; j < MAX; j++) {
                if (matrizAdj[i][j] == 1) {
                    temAresta = true;
                    break;
                }
            }

            if (temAresta) {
                verticesComArestas.add(i);
            }
        }
        return verticesComArestas;
    }

    public void imprimirMatriz() {
        System.out.println("\nMatriz de Adjacência:");
        System.out.print("  "); // Cabeçalho das colunas
        for (int k = 0; k < MAX; k++) {
            System.out.print(k + " ");
        }
        System.out.println();

        for (int i = 0; i < MAX; i++) {
            System.out.print(i + " "); // Rótulo da linha
            for (int j = 0; j < MAX; j++) {
                System.out.print(matrizAdj[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }
}