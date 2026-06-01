
public class Main {

    public static void main(String[] args) {
        String[] pontos = {
                "Parque das Esculturas",
                "Santuario de Azambuja",
                "Praca Barao de Schneeburg",
                "Morro do Rosario",
                "Parque Zoobotanico"
        };

        int INF = Grafo.INF;
        int[][] distancia = {
                {   0,   5,   3, INF,   8 },
                {   5,   0,   2,   6, INF },
                {   3,   2,   0,   4,   7 },
                { INF,   6,   4,   0,   3 },
                {   8, INF,   7,   3,   0 }
        };

        Grafo grafo = new Grafo(pontos, distancia);
        Exibidor.exibirCabecalho();
        Exibidor.exibirPontos(grafo);

        System.out.println(">>> Matriz Inicial de Distancias (km):");
        System.out.println("    (INF = sem conexao direta)");
        System.out.println();
        Exibidor.exibirMatriz(grafo);


        FloydWarshall fw = new FloydWarshall(grafo);
        fw.executar();

        System.out.println();
        System.out.println(">>> Matriz Final - Menores Caminhos:");
        System.out.println();
        Exibidor.exibirMatriz(grafo);

        Exibidor.exibirResultados(grafo);
        Exibidor.exibirRodape();
    }
}