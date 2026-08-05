/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Caso1;

/**
 *
 * @author aleja
 */
public class ArbolFamilia {

    private Nodo raiz;

    public ArbolFamilia() {
        this.raiz = null;
    }

    public Nodo getRaiz() {
        return raiz;
    }

    public void setRaiz(Nodo raiz) {
        this.raiz = raiz;
    }

    
    public int altura(Nodo n) {
        if (n == null) {
            return 0;
        }
        int alturaIzq = altura(n.getIzquierda());
        int alturaDer = altura(n.getDerecha());
        if (alturaIzq > alturaDer) {
            return alturaIzq + 1;
        } else {
            return alturaDer + 1;
        }
    }

    )
    public int contarHojas(Nodo n) {
        if (n == null) {
            return 0;
        }
        if (n.getIzquierda() == null && n.getDerecha() == null) {
            return 1;
        }
        return contarHojas(n.getIzquierda()) + contarHojas(n.getDerecha());
    }

    
    public boolean esBalanceado(Nodo n) {
        if (n == null) {
            return true;
        }
        int alturaIzq = altura(n.getIzquierda());
        int alturaDer = altura(n.getDerecha());
        int diferencia = Math.abs(alturaIzq - alturaDer);

        if (diferencia <= 1 && esBalanceado(n.getIzquierda()) && esBalanceado(n.getDerecha())) {
            return true;
        }
        return false;
    }

    
    public void inorden(Nodo n) {
        if (n != null) {
            inorden(n.getIzquierda());
            System.out.print(n.getDato() + "  ");
            inorden(n.getDerecha());
        }
    }
}
