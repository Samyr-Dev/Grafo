# 📚 Grafo: Implementação em Matriz de Adjacência

[![NPM](https://img.shields.io/npm/l/react)](https://github.com/Samyr-Dev/Grafo/blob/main/LICENSE)

## 📝 Descrição do Projeto

Este repositório contém a implementação de um grafo não-direcionado utilizando o conceito de **Matriz de Adjacência** na linguagem Java. O projeto foca em demonstrar as operações fundamentais de gerenciamento de arestas e análise de conectividade para um número fixo de vértices (`MAX = 5`).


![Image of adjacency matrix representation of a graph](https://github.com/Samyr-Dev/Grafo/blob/main/assets/grefo.jpg)


## 🚀 Tecnologias Utilizadas

* **Linguagem:** Java
* **Estrutura de Dados:** Matriz de Adjacência (`int[][]`)

## ✨ Funcionalidades Implementadas

O projeto é encapsulado na classe `GrafoMatriz` e oferece as seguintes operações, incluindo validações de integridade do grafo:

| Funcionalidade | Descrição | Validações Adicionais |
| :--- | :--- | :--- |
| `inserirAresta(v1, v2)` | Adiciona uma aresta entre dois vértices. | Impede Self-Loop e Aresta Duplicada. |
| `removerAresta(v1, v2)` | Remove a aresta entre dois vértices. | Verifica se a aresta realmente existe antes de remover. |
| `calcularGrau(v)` | Calcula e retorna o grau (número de conexões) de um vértice específico. | N/A |
| `listarVerticesComArestas()` | Lista todos os vértices que possuem pelo menos uma conexão (não estão isolados). | N/A |
| `imprimirMatriz()` | Exibe a representação atual do grafo como uma matriz de adjacência. | N/A |

## 📁 Estrutura do Código

O projeto é composto por duas classes principais:

| Arquivo | Descrição |
| :--- | :--- |
| `GrafoMatriz.java` | Contém a lógica principal da estrutura do grafo e todas as operações listadas acima. |
| `Main.java` | Contém a função `main` para demonstrar o uso da classe `GrafoMatriz`, realizando testes de inserção, remoção, validações e cálculo de grau. |

## ⚙️ Como Executar

Para executar este projeto em sua máquina:

### Pré-requisitos

Certifique-se de ter o **JDK (Java Development Kit)** instalado (versão 8 ou superior).

### 1. Clonar o Repositório

```bash
git clone https://github.com/Samyr-Dev/Grafo
```

### 2. Compilar e Executar (Via Terminal)
Se você não estiver usando um IDE (como IntelliJ ou VS Code):

# Compila as classes Java
javac GrafoMatriz.java Main.java

# Executa a classe principal para rodar os testes
java Main

### 3. Visualizar a Saída
A classe Main.java fará várias operações no grafo e imprimirá a matriz de adjacência, os graus dos vértices e as mensagens de validação no console para demonstrar o funcionamento de todas as funções.

---

## 🧑‍💻 Autor

**Samyr Silva Tertuliano Deusdará**

🔗 [Linkedin](https://www.linkedin.com/in/samyrtertuliano)
