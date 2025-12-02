/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Administrativo.GestionPersonal;

public class Personal {
    
    int id;
    String nombre;
    String apellido;
    String cargo;
    double salario;

    public Personal(int id, String nombre, String apellido, String cargo, double salario) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.cargo = cargo;
        this.salario = salario;
    }

    @Override
    public String toString() {
        return "ID: " + id +
               "\nNombre: " + nombre +
               "\nApellido: " + apellido +
               "\nCargo: " + cargo +
               "\nSalario: " + salario + "\n";
    }
}
