
public class FloydWarshall {

    private Grafo grafo;

    public FloydWarshall(Grafo grafo) {
        this.grafo = grafo;
    }
    public void executar() {

        int n = grafo.n;
        int[][] dist = grafo.distancia;
        String[] pontos = grafo.pontos;
        System.out.println();
        System.out.println(">>> Executando Floyd-Warshall passo a passo...");
        System.out.println();

        for (int k = 0; k < n; k++) {

            System.out.println("------------------------------------------");
            System.out.println("  Intermediario k = [" + k + "] " + pontos[k]);
            System.out.println("------------------------------------------");

            for (int i = 0; i < n; i++) {

                for (int j = 0; j < n; j++) {


                    if (dist[i][k] != Grafo.INF && dist[k][j] != Grafo.INF) {
                        int novoCaminho = dist[i][k] + dist[k][j];

                        if (novoCaminho < dist[i][j]) {
                            System.out.println("  Melhorando: " + pontos[i]
                                    + " -> " + pontos[j]
                                    + " | Antes: " + dist[i][j] + " km"
                                    + " | Agora: " + novoCaminho + " km"
                                    + " (via " + pontos[k] + ")");
                            dist[i][j] = novoCaminho;
                        }
                    }
                }
            }

            System.out.println();
            System.out.println("  Matriz apos considerar intermediario [" + k + "]:");
            Exibidor.exibirMatriz(grafo);
        }
    }
}