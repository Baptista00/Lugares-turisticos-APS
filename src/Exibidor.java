public class Exibidor {

    public static void exibirCabecalho() {
        System.out.println("==============================================");
        System.out.println("   GPS TURISTICO DE BRUSQUE - SC");
        System.out.println("   Algoritmo de Floyd-Warshall");
        System.out.println("==============================================");
        System.out.println();
    }

    public static void exibirPontos(Grafo grafo) {
        System.out.println(">>> Pontos Turisticos Cadastrados:");
        for (int i = 0; i < grafo.n; i++) {
            System.out.println("  [" + i + "] " + grafo.pontos[i]);
        }
        System.out.println();
    }

    public static void exibirMatriz(Grafo grafo) {
        int n = grafo.n;
        int[][] mat = grafo.distancia;

        System.out.print("       ");
        for (int j = 0; j < n; j++) {
            System.out.printf("  [%d]  ", j);
        }
        System.out.println();
        System.out.println("       " + "-------".repeat(n));

        for (int i = 0; i < n; i++) {
            System.out.printf("  [%d]  ", i);
            for (int j = 0; j < n; j++) {
                if (mat[i][j] == Grafo.INF) {
                    System.out.print("  INF  "); // sem conexão direta
                } else {
                    System.out.printf("  %3d  ", mat[i][j]); // distância em km
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void exibirResultados(Grafo grafo) {
        System.out.println(">>> Menor distancia entre todos os pares:");
        System.out.println();

        for (int i = 0; i < grafo.n; i++) {
            for (int j = i + 1; j < grafo.n; j++) {
                if (grafo.distancia[i][j] != Grafo.INF) {
                    System.out.printf("  De %-28s ate %-28s -> %d km%n",
                            grafo.pontos[i], grafo.pontos[j], grafo.distancia[i][j]);
                } else {
                    System.out.printf("  De %-28s ate %-28s -> Sem caminho!%n",
                            grafo.pontos[i], grafo.pontos[j]);
                }
            }
        }
    }

    public static void exibirRodape() {
        System.out.println();
        System.out.println("==============================================");
        System.out.println("   Processamento finalizado com sucesso!");
        System.out.println("==============================================");
    }
}