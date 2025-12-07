import java.util.Scanner;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        GrafoMatriz grafo = new GrafoMatriz();

        // 1. Configuração Inicial
        System.out.println("--- 1. Grafo Inicial (Arestas: 0-1, 0-2, 1-3, 2-4) ---");
        grafo.inserirAresta(0, 1);
        grafo.inserirAresta(0, 2);
        grafo.inserirAresta(1, 3);
        grafo.inserirAresta(2, 4);

        grafo.imprimirMatriz();
        System.out.println("Grau do Vértice 3: " + grafo.calcularGrau(3));
        System.out.println("Vértices ativos: " + grafo.listarVerticesComArestas());
        System.out.println("------------------------------------------------------\n");


        // 2. Teste de Remoção (Restaurado)
        System.out.println("--- 2. Removendo Aresta (0, 2) e (1, 3) ---");
        grafo.removerAresta(0, 3);
        grafo.removerAresta(1, 3);

        System.out.println("\n--- Grafo Após Remoções ---");
        grafo.imprimirMatriz();
        System.out.println("Grau do Vértice 0 (Após Remoção de 0-2): " + grafo.calcularGrau(0)); // Esperado: 1
        System.out.println("Grau do Vértice 3 (Isolado): " + grafo.calcularGrau(3)); // Esperado: 0
        System.out.println("Vértices ativos: " + grafo.listarVerticesComArestas()); // Esperado: [0, 1, 2, 4]
        System.out.println("------------------------------------------------------\n");


        // 3. Teste de Validações de Inserção
        System.out.println("--- 3. Teste de Validações Adicionais na Inserção ---");

        // VALIDAÇÂO ADICIONAL - Teste de Vértice inválido (fora do limite MAX=5)
        System.out.println(" --- Tentando inserir aresta (5, 1) --- ");
        grafo.inserirAresta(7, 1);

        // Teste de Aresta Duplicada (0, 1 já existe)
        System.out.println("--- Tentando inserir aresta (0, 1) --- ");
        grafo.inserirAresta(0, 1);

        // Teste de Self-Loop
        System.out.println("--- Tentando inserir aresta (3, 3) --- ");
        grafo.inserirAresta(3, 3);

        System.out.println("------------------------------------------------------\n");


        // 4. Inserção bem-sucedida final
        System.out.println("--- 4. Inserindo nova aresta (1, 4) ---");
        grafo.inserirAresta(1, 4);

        System.out.println("\n--- Grafo Final ---");
        grafo.imprimirMatriz();
        System.out.println("Grau do Vértice 1 (Após inserções e remoções): " + grafo.calcularGrau(1)); // Esperado: 1 (conexão 1-4)
        System.out.println("Vértices ativos: " + grafo.listarVerticesComArestas());

        sc.close();
    }
}