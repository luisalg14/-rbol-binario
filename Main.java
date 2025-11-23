/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.luisa.tarea;

import java.util.*;

class Nodo {
    Comparable clave;
    Nodo izq, der;

    public Nodo(Comparable clave) {
        this.clave = clave;
        izq = der = null;
    }
}

class ABB {
    Nodo raiz;

    // ========== INSERTAR ==========
    public void insertar(Comparable clave) {
        raiz = insertarRec(raiz, clave);
    }

    private Nodo insertarRec(Nodo raiz, Comparable clave) {
        if (raiz == null)
            return new Nodo(clave);

        if (clave.compareTo(raiz.clave) < 0)
            raiz.izq = insertarRec(raiz.izq, clave);
        else if (clave.compareTo(raiz.clave) > 0)
            raiz.der = insertarRec(raiz.der, clave);

        return raiz;
    }

    // ========== BUSCAR ==========
    public boolean buscar(Comparable clave) {
        System.out.print("Recorrido de búsqueda: ");
        return buscarRec(raiz, clave);
    }

    private boolean buscarRec(Nodo raiz, Comparable clave) {
        if (raiz == null) {
            System.out.print("None ");
            return false;
        }
        System.out.print(raiz.clave + " → ");

        if (clave.equals(raiz.clave))
            return true;
        else if (clave.compareTo(raiz.clave) < 0)
            return buscarRec(raiz.izq, clave);
        else
            return buscarRec(raiz.der, clave);
    }

    // ========== ENCONTRAR MÍNIMO ==========
    private Comparable minValor(Nodo raiz) {
        while (raiz.izq != null)
            raiz = raiz.izq;
        return raiz.clave;
    }

    // ========== ELIMINAR ==========
    public void eliminar(Comparable clave) {
        raiz = eliminarRec(raiz, clave);
    }

    private Nodo eliminarRec(Nodo raiz, Comparable clave) {
        if (raiz == null)
            return raiz;

        if (clave.compareTo(raiz.clave) < 0)
            raiz.izq = eliminarRec(raiz.izq, clave);
        else if (clave.compareTo(raiz.clave) > 0)
            raiz.der = eliminarRec(raiz.der, clave);
        else {
            if (raiz.izq == null)
                return raiz.der;
            else if (raiz.der == null)
                return raiz.izq;

            raiz.clave = minValor(raiz.der);
            raiz.der = eliminarRec(raiz.der, (Comparable) raiz.clave);
        }
        return raiz;
    }

    // ========== RECORRIDOS ==========
    public void inorder() {
        inorderRec(raiz);
        System.out.println();
    }

    private void inorderRec(Nodo raiz) {
        if (raiz != null) {
            inorderRec(raiz.izq);
            System.out.print(raiz.clave + " ");
            inorderRec(raiz.der);
        }
    }

    public void preorder() {
        preorderRec(raiz);
        System.out.println();
    }

    private void preorderRec(Nodo raiz) {
        if (raiz != null) {
            System.out.print(raiz.clave + " ");
            preorderRec(raiz.izq);
            preorderRec(raiz.der);
        }
    }

    public void postorder() {
        postorderRec(raiz);
        System.out.println();
    }

    private void postorderRec(Nodo raiz) {
        if (raiz != null) {
            postorderRec(raiz.izq);
            postorderRec(raiz.der);
            System.out.print(raiz.clave + " ");
        }
    }

    // ========== DIBUJAR ÁRBOL ==========
    public void imprimirArbol() {
        imprimirRec(raiz, 0);
    }

    private void imprimirRec(Nodo raiz, int nivel) {
        if (raiz == null)
            return;

        imprimirRec(raiz.der, nivel + 1);

        for (int i = 0; i < nivel; i++)
            System.out.print("   ");

        System.out.println(raiz.clave);

        imprimirRec(raiz.izq, nivel + 1);
    }
}

public class Main {
    static void buscarClave(ABB arbol, Comparable clave) {
        System.out.println("\nBuscando clave: " + clave);
        if (arbol.buscar(clave))
            System.out.println("\nResultado: ✔ ENCONTRADA");
        else
            System.out.println("\nResultado: ❌ NO encontrada");
    }

    public static void main(String[] args) {

        // ============================================
        // 1) CREACIÓN DE ÁRBOLES
        // ============================================
        ABB A = new ABB();
        int[] datosA = {10,43,24,-10,54,0,23,82,43};
        for (int x : datosA) A.insertar(x);

        ABB B = new ABB();
        int[] datosB = {32,67,43,25,52,56,78,64,23,67};
        for (int x : datosB) B.insertar(x);

        ABB C = new ABB();
        char[] datosC = {'A','Y','E','F','G','X','W','U','Z','R','B'};
        for (char x : datosC) C.insertar(x);

        // ============================================
        // 2) BÚSQUEDAS
        // ============================================
        System.out.println("\n================ Árbol A ==================");
        buscarClave(A, 22);
        buscarClave(A, 0);
        buscarClave(A, 24);
        buscarClave(A, 23);

        System.out.println("\n================ Árbol B ==================");
        buscarClave(B, 23);
        buscarClave(B, 24);
        buscarClave(B, 25);

        System.out.println("\n================ Árbol C ==================");
        buscarClave(C, 'U');
        buscarClave(C, 'V');
        buscarClave(C, 'W');

        // ============================================
        // 3) INSERTAR NUEVOS ELEMENTOS
        // ============================================
        System.out.println("\nInsertando en A: -5,-3,22,44");
        A.insertar(-5); A.insertar(-3); A.insertar(22); A.insertar(44);

        System.out.println("Insertando en B: 24,26,27");
        B.insertar(24); B.insertar(26); B.insertar(27);

        System.out.println("Insertando en C: L,M,N,O");
        C.insertar('L'); C.insertar('M'); C.insertar('N'); C.insertar('O');

        // ============================================
        // 4) ELIMINACIONES
        // ============================================
        System.out.println("\nEliminando de A: 10,54,82");
        A.eliminar(10);
        A.eliminar(54);
        A.eliminar(82);

        // ============================================
        // 5) IMPRESIÓN FINAL DE LOS ÁRBOLES
        // ============================================
        System.out.println("\n========= ÁRBOL A FINAL =========");
        A.imprimirArbol();
        System.out.println("\nInorder:");
        A.inorder();

        System.out.println("\n========= ÁRBOL B FINAL =========");
        B.imprimirArbol();
        System.out.println("\nInorder:");
        B.inorder();

        System.out.println("\n========= ÁRBOL C FINAL =========");
        C.imprimirArbol();
        System.out.println("\nInorder:");
        C.inorder();
    }
}
    

