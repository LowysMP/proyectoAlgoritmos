/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Administrativo.GestionPersonal;

public class NodoPersonal {
    
    Personal persona;
    NodoPersonal izquierda;
    NodoPersonal derecha;
    int altura;

    public NodoPersonal(Personal p) {
        persona = p;
        altura = 1;
    }

}
