/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Caso1;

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

    public static void main(String[] args) {

        
        Nodo abuelo = new Nodo("Abuelo");
        Nodo padre = new Nodo("Padre");
        Nodo tio = new Nodo("Tio");
        Nodo yo = new Nodo("Yo");
        Nodo hermana = new Nodo("Hermana");
        Nodo primo1 = new Nodo("Primo1");
        Nodo primo2 = new Nodo("Primo2");

        
        abuelo.setIzquierda(padre);
        abuelo.setDerecha(tio);

        padre.setIzquierda(yo);
        padre.setDerecha(hermana);

        tio.setIzquierda(primo1);
        tio.setDerecha(primo2);

        
        ArbolFamilia arbol = new ArbolFamilia();
        arbol.setRaiz(abuelo);

        
        System.out.println("Recorrido inorden del arbol:");
        arbol.inorden(arbol.getRaiz());
        System.out.println("\n");

        
        System.out.println("a. Altura del arbol: " + arbol.altura(arbol.getRaiz()));
        System.out.println("b. Cantidad de nodos hoja: " + arbol.contarHojas(arbol.getRaiz()));
        System.out.println("c. Es un arbol balanceado: " + arbol.esBalanceado(arbol.getRaiz()));
    }
}
