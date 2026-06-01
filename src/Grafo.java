public class Grafo {

    public static final int INF = 9999;
    public int n;
    public String[] pontos;
    public int[][] distancia;

    public Grafo(String[] pontos, int[][] distancia) {
        this.pontos = pontos;
        this.distancia = distancia;
        this.n = pontos.length; // calcula automaticamente a quantidade
    }
}