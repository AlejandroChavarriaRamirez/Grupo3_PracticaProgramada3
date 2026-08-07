package Caso2;

/**
 *
 * Integrantes:
 * Alejandro Chavarria Ramirez
 * Andres Brenes Herrera
 * Saul Amir Alvarado Montero
 * Josel Pablo Vargas Calderon
 * 
 */
public class Principal {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //Caso #2: Red de Transporte Urbano
        Grafo g = new Grafo(new String[]{"A", "B", "C", "D", "E"});

        //conexiones con su peso en kilometros
        g.agregarConexion("A", "B", 3);
        g.agregarConexion("A", "C", 2);
        g.agregarConexion("B", "D", 4);
        g.agregarConexion("C", "D", 1);
        g.agregarConexion("C", "E", 5);
        g.agregarConexion("D", "E", 3);

        g.mostrarMatriz();

        //a. ruta mas corta de A hasta E con Dijkstra
        System.out.println("");
        g.dijkstra("A", "E");

        //b. el grafo es dirigido o no dirigido
        System.out.println("");
        System.out.println("El grafo es DIRIGIDO: cada arista se da en un solo sentido");
        System.out.println("(A -> B, pero no B -> A), por eso la matriz no es simetrica.");
    }

}
