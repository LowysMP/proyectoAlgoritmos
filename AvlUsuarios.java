/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Administrativo.GestionUsuarios;

public class AvlUsuarios {


    class Nodo {
        Usuario usuario;
        int key;
        int altura;
        Nodo izq, der;

        Nodo(Usuario u) {
            this.usuario = u;
            this.key = u.getId();
            this.altura = 1;
        }
    }

    private Nodo raiz;

    private int altura(Nodo n) {
        return n == null ? 0 : n.altura;
    }

    private int getBalance(Nodo n) {
        return n == null ? 0 : altura(n.izq) - altura(n.der);
    }

    private Nodo rotarDerecha(Nodo y) {
        Nodo x = y.izq;
        Nodo t2 = x.der;

        x.der = y;
        y.izq = t2;

        y.altura = 1 + Math.max(altura(y.izq), altura(y.der));
        x.altura = 1 + Math.max(altura(x.izq), altura(x.der));

        return x;
    }

    private Nodo rotarIzquierda(Nodo x) {
        Nodo y = x.der;
        Nodo t2 = y.izq;

        y.izq = x;
        x.der = t2;

        x.altura = 1 + Math.max(altura(x.izq), altura(x.der));
        y.altura = 1 + Math.max(altura(y.izq), altura(y.der));

        return y;
    }

    private Nodo insertar(Nodo nodo, Usuario u) {

        if (nodo == null)
            return new Nodo(u);

        if (u.getId() < nodo.key)
            nodo.izq = insertar(nodo.izq, u);
        else if (u.getId() > nodo.key)
            nodo.der = insertar(nodo.der, u);
        else
            return nodo;

        nodo.altura = 1 + Math.max(altura(nodo.izq), altura(nodo.der));

        int balance = getBalance(nodo);

        if (balance > 1 && u.getId() < nodo.izq.key)
            return rotarDerecha(nodo);

        if (balance < -1 && u.getId() > nodo.der.key)
            return rotarIzquierda(nodo);

        if (balance > 1 && u.getId() > nodo.izq.key) {
            nodo.izq = rotarIzquierda(nodo.izq);
            return rotarDerecha(nodo);
        }

        if (balance < -1 && u.getId() < nodo.der.key) {
            nodo.der = rotarDerecha(nodo.der);
            return rotarIzquierda(nodo);
        }

        return nodo;
    }

    public void agregar(Usuario u) {
        raiz = insertar(raiz, u);
    }

    // =============== BUSCAR ===============
    public Usuario buscar(int id) {
        Nodo actual = raiz;
        while (actual != null) {
            if (id < actual.key)
                actual = actual.izq;
            else if (id > actual.key)
                actual = actual.der;
            else
                return actual.usuario;
        }
        return null;
    }

    private Nodo minValueNode(Nodo n) {
        Nodo actual = n;
        while (actual.izq != null)
            actual = actual.izq;
        return actual;
    }

    private Nodo eliminar(Nodo nodo, int key) {
        if (nodo == null)
            return nodo;

        if (key < nodo.key)
            nodo.izq = eliminar(nodo.izq, key);
        else if (key > nodo.key)
            nodo.der = eliminar(nodo.der, key);
        else {
            if ((nodo.izq == null) || (nodo.der == null)) {
                Nodo temp = (nodo.izq != null) ? nodo.izq : nodo.der;
                if (temp == null) {
                    nodo = null;
                } else {
                    nodo = temp;
                }
            } else {
                Nodo temp = minValueNode(nodo.der);
                nodo.usuario = temp.usuario;
                nodo.key = temp.key;
                nodo.der = eliminar(nodo.der, temp.key);
            }
        }

        if (nodo == null)
            return nodo;

        nodo.altura = 1 + Math.max(altura(nodo.izq), altura(nodo.der));

        int balance = getBalance(nodo);

        if (balance > 1 && getBalance(nodo.izq) >= 0)
            return rotarDerecha(nodo);

        if (balance > 1 && getBalance(nodo.izq) < 0) {
            nodo.izq = rotarIzquierda(nodo.izq);
            return rotarDerecha(nodo);
        }

        if (balance < -1 && getBalance(nodo.der) <= 0)
            return rotarIzquierda(nodo);

        if (balance < -1 && getBalance(nodo.der) > 0) {
            nodo.der = rotarDerecha(nodo.der);
            return rotarIzquierda(nodo);
        }

        return nodo;
    }

    public void eliminar(int id) {
        raiz = eliminar(raiz, id);
    }

    private void enOrden(Nodo nodo, StringBuilder sb) {
        if (nodo != null) {
            enOrden(nodo.izq, sb);
            sb.append(nodo.usuario.toString()).append("\n");
            enOrden(nodo.der, sb);
        }
    }

    public String listarUsuarios() {
        StringBuilder sb = new StringBuilder();
        enOrden(raiz, sb);
        return sb.toString();
    }
}
