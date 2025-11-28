import java.util.Scanner;

public class GrafoMatriz {
    private static final int MAX = 5;
    private int[][] matrizAdj;


    public GrafoMatriz() {
        matrizAdj = new int[MAX][MAX];
    }

    public void inserirAresta(int v1, int v2) {
        if (v1 >= 0 && v1 < MAX && v2 >= 0 && v2 < MAX) {
            matrizAdj[v1][v2] = 1;
            matrizAdj[v2][v1] = 1;
        } else {
            System.out.println("Erro: vértice inválido!");
        }
    }

    public void imprimirMatriz() {
        System.out.println("\nMatriz de Adjacência:");
        for (int i = 0; i < MAX; i++) {
            for (int j = 0; j < MAX; j++) {
                System.out.print(matrizAdj[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }



}
