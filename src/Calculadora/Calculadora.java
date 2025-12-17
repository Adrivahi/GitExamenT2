/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Calculadora;

/**
 *
 * @author Adrian Valle Hidalgo
 */
public class Calculadora {
    // Atributos de la clase
    private double numero1, numero2;

    // Constructores

    public calculadora(double numero1, double numero2){
        this.numero1=numero1;
        this.numero2=numero2;
    }
    // Métodos sets and gets

    public void setNumero1(double numero1) {
        this.numero1=numero1;
    }
    public void setNumero2(double numero2) {
        this.numero2=numero2;
    }

    public double getNumero1(){
        return numero1;
    }
    public double getNumero2(){
        return numero2;
    }
    
    //métodos de la clase

    public double suma() {
        double suma=numero1+numero2;
        return suma;
    }

    public double resta() {
        double resta=numero1-numero2;
        return resta;
    }
    
    public double multiplicacion(){
        double multiplicacion=numero1*numero2;
        return multiplicacion;
    }
    public double division() {
        double division=numero1/numero2;
        return division;
    }
}
