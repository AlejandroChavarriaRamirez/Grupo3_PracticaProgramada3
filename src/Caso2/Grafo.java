package Caso2;

/**
 *
 * @author Usuario
 */
public class Grafo {

    private String nodos[];
    private int matriz[][];

    public Grafo(String nodos[]) {
        this.nodos = nodos;
        matriz = new int[nodos.length][nodos.length];
    }


    private int indice(String nodo) {
        for (int i = 0; i < nodos.length; i++) {
            if (nodos[i].equals(nodo)) {
                return i;
            }
        }
        return -1;
    }


    public void agregarConexion(String origen, String destino, int peso) {
        matriz[indice(origen)][indice(destino)] = peso;
    }


    public void mostrarMatriz() {
        System.out.println("Matriz de Adyacencia (0 = sin conexion)");
        for (int i = 0; i < nodos.length; i++) {
            for (int j = 0; j < nodos.length; j++) {
                System.out.print(matriz[i][j] + "\t");
            }
            System.out.println("");
        }
    }


    public void dijkstra(String origen, String destino) {
        int n = nodos.length;
        int distancia[] = new int[n];
        int previo[] = new int[n];
        boolean visitado[] = new boolean[n];

        for (int i = 0; i < n; i++) {
            distancia[i] = 9999; //distancia todavia desconocida
            previo[i] = -1;
        }
        distancia[indice(origen)] = 0;

        for (int paso = 0; paso < n; paso++) {
            //se escoge el nodo no visitado con la menor distancia
            int actual = -1;
            for (int i = 0; i < n; i++) {
                if (!visitado[i] && (actual == -1 || distancia[i] < distancia[actual])) {
                    actual = i;
                }
            }
            visitado[actual] = true;

            //se revisan los vecinos del nodo actual
            for (int j = 0; j < n; j++) {
                if (matriz[actual][j] != 0 && distancia[actual] + matriz[actual][j] < distancia[j]) {
                    distancia[j] = distancia[actual] + matriz[actual][j];
                    previo[j] = actual;
                }
            }
        }


        int i = indice(destino);
        String ruta = nodos[i];
        while (previo[i] != -1) {
            i = previo[i];
            ruta = nodos[i] + " -> " + ruta;
        }

        System.out.println("Ruta mas corta de " + origen + " a " + destino + ": " + ruta);
        System.out.println("Distancia total: " + distancia[indice(destino)] + " km");
    }

}
