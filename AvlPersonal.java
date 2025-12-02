/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Administrativo.GestionPersonal;

public class AvlPersonal {

    private NodoPersonal raiz;

    

    private int altura(NodoPersonal n) {
        return n == null ? 0 : n.altura;
    }

    private int obtenerBalance(NodoPersonal n) {
        return n == null ? 0 : altura(n.izquierda) - altura(n.derecha);
    }

    private NodoPersonal rotarDerecha(NodoPersonal y) {
        NodoPersonal x = y.izquierda;
        NodoPersonal T2 = x.derecha;

        x.derecha = y;
        y.izquierda = T2;

        y.altura = Math.max(altura(y.izquierda), altura(y.derecha)) + 1;
        x.altura = Math.max(altura(x.izquierda), altura(x.derecha)) + 1;

        return x;
    }

    private NodoPersonal rotarIzquierda(NodoPersonal x) {
        NodoPersonal y = x.derecha;
        NodoPersonal T2 = y.izquierda;

        y.izquierda = x;
        x.derecha = T2;

        x.altura = Math.max(altura(x.izquierda), altura(x.derecha)) + 1;
        y.altura = Math.max(altura(y.izquierda), altura(y.derecha)) + 1;

        return y;
    }

    

    public void insertar(Personal p) {
        raiz = insertarRec(raiz, p);
    }

    private NodoPersonal insertarRec(NodoPersonal nodo, Personal p) {

        if (nodo == null) return new NodoPersonal(p);

        if (p.id < nodo.persona.id)
            nodo.izquierda = insertarRec(nodo.izquierda, p);
        else if (p.id > nodo.persona.id)
            nodo.derecha = insertarRec(nodo.derecha, p);
        else
            return nodo; // no duplicados

        nodo.altura = Math.max(altura(nodo.izquierda), altura(nodo.derecha)) + 1;
        int balance = obtenerBalance(nodo);

        // Rotaciones
        if (balance > 1 && p.id < nodo.izquierda.persona.id)
            return rotarDerecha(nodo);

        if (balance < -1 && p.id > nodo.derecha.persona.id)
            return rotarIzquierda(nodo);

        if (balance > 1 && p.id > nodo.izquierda.persona.id) {
            nodo.izquierda = rotarIzquierda(nodo.izquierda);
            return rotarDerecha(nodo);
        }

        if (balance < -1 && p.id < nodo.derecha.persona.id) {
            nodo.derecha = rotarDerecha(nodo.derecha);
            return rotarIzquierda(nodo);
        }

        return nodo;
    }

    

    public Personal buscar(int id) {
        return buscarRec(raiz, id);
    }

    private Personal buscarRec(NodoPersonal nodo, int id) {

        if (nodo == null) return null;

        if (id == nodo.persona.id) return nodo.persona;

        if (id < nodo.persona.id)
            return buscarRec(nodo.izquierda, id);

        return buscarRec(nodo.derecha, id);
    }

    

    public void eliminar(int id) {
        raiz = eliminarRec(raiz, id);
    }

    private NodoPersonal eliminarRec(NodoPersonal nodo, int id) {

        if (nodo == null) return null;

        if (id < nodo.persona.id) {
            nodo.izquierda = eliminarRec(nodo.izquierda, id);
        }
        else if (id > nodo.persona.id) {
            nodo.derecha = eliminarRec(nodo.derecha, id);
        }
        else {
            // Encontrado
            if (nodo.izquierda == null || nodo.derecha == null) {
                nodo = (nodo.izquierda != null) ? nodo.izquierda : nodo.derecha;
            } else {
                NodoPersonal min = minimo(nodo.derecha);
                nodo.persona = min.persona;
                nodo.derecha = eliminarRec(nodo.derecha, min.persona.id);
            }
        }

        if (nodo == null) return null;

        nodo.altura = Math.max(altura(nodo.izquierda), altura(nodo.derecha)) + 1;
        int balance = obtenerBalance(nodo);

        if (balance > 1 && obtenerBalance(nodo.izquierda) >= 0)
            return rotarDerecha(nodo);

        if (balance > 1 && obtenerBalance(nodo.izquierda) < 0) {
            nodo.izquierda = rotarIzquierda(nodo.izquierda);
            return rotarDerecha(nodo);
        }

        if (balance < -1 && obtenerBalance(nodo.derecha) <= 0)
            return rotarIzquierda(nodo);

        if (balance < -1 && obtenerBalance(nodo.derecha) > 0) {
            nodo.derecha = rotarDerecha(nodo.derecha);
            return rotarIzquierda(nodo);
        }

        return nodo;
    }

    private NodoPersonal minimo(NodoPersonal nodo) {
        while (nodo.izquierda != null)
            nodo = nodo.izquierda;
        return nodo;
    }

    

    public String listar() {
        StringBuilder sb = new StringBuilder();
        listarRec(raiz, sb);
        return sb.toString();
    }

    private void listarRec(NodoPersonal nodo, StringBuilder sb) {
        if (nodo != null) {
            listarRec(nodo.izquierda, sb);
            sb.append(nodo.persona.toString()).append("\n");
            listarRec(nodo.derecha, sb);
        }
    }

}

