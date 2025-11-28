import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        GrafoMatriz grafo = new GrafoMatriz();

        grafo.inserirAresta(0, 1);
        grafo.inserirAresta(0, 2);
        grafo.inserirAresta(1, 3);
        grafo.inserirAresta(2, 4);


        grafo.imprimirMatriz();

        sc.close();

    }
}