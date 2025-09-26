/*
 * Proyecto: Implementación de Pila (Stack) con Arreglos
 * Creado por: Miguel Macias
 * Fecha de Creación: 25 de julio de 2025
 * Descripción: Clase principal que demuestra la implementación de una estructura de datos de Pila utilizando un arreglo estático.
 */
package com.mycompany.__05;

import java.util.Scanner;

public class App {

    static Scanner l = new Scanner(System.in);
    static Scanner s = new Scanner(System.in);
    static Herramienta[] Pila = new Herramienta[10];
    static int Cima = -1, TamPila = 10;

    public static void Inicializa_Pila() {
        for (int i = 0; i < TamPila; i++) {
            Pila[i] = new Herramienta();
        }
        Vaciar_Pila();
    }

    public static void Vaciar_Pila() {
        if (PilaVacia()) {
            System.out.println("Pila Vacia");
        } else {
            System.out.println("pos\tcodigo \tNombre \tExistencia \tPrecio \tEspecificaciones ");
        }

        for (int i = 0; i <= Cima; i++) {
            System.out.println(i + "\t");
            System.out.print(Pila[i].getCodigo() + "\t");
            System.out.print(Pila[i].getNombre() + "\t");
            System.out.print(Pila[i].getExistencia() + "\t");
            System.out.print(Pila[i].getPrecio() + "\t");
            System.out.println(Pila[i].getEspecific() + "\t");
        }
        System.out.println("Cima = " + Cima);
    }

    public static boolean PilaVacia() {
        return Cima == -1;

    }

    public static boolean PilaLlena() {
        return Cima == 9;
    }

    public static void Meter(Herramienta x) {
        Cima++;
        Pila[Cima] = x;
    }
    
    public static void Sacar () {
        if(PilaVacia()){
            System.out.println("Pila Vacia");
        }else{
            
        
        System.out.println("pos\tcodigo \tNombre \tExistencia \tPrecio \tEspecificaciones ");
        System.out.println(Cima + "\t");
            System.out.print(Pila[Cima].getCodigo() + "\t");
            System.out.print(Pila[Cima].getNombre() + "\t");
            System.out.print(Pila[Cima].getExistencia() + "\t");
            System.out.print(Pila[Cima].getPrecio() + "\t");
            System.out.println(Pila[Cima].getEspecific() + "\t");
            Cima--;
        }
    }

    public static void main(String[] args) {
        Inicializa_Pila();
        int op = 0;
        while (op != 4) {

            System.out.println(" **** M  E  N  U ****  ");
            System.out.println("1. Meter (Push)");
            System.out.println("2. Sacar(Pop)");
            System.out.println("3. Vaciar pila");
            System.out.println("4. Terminar");
            op = l.nextInt();

            switch (op) {
                case 1:
                    System.out.println("Meter(Push) ");
                    if (PilaLlena()) {
                        System.out.println("Pila llena");
                    } else {
                        Herramienta x = new Herramienta();
                        System.out.println("Codigo");
                        x.setCodigo(l.nextInt());
                        System.out.println("Nombre");
                        x.setNombre(s.nextLine());
                        System.out.println("Cantidad");
                        x.setExistencia(l.nextInt());
                        System.out.println("Precio");
                        x.setPrecio(l.nextFloat());
                        System.out.println("Especificacion");
                        x.setEspecificacion(s.nextLine());
                        Meter(x);

                    }

                    break;
                case 2:
                    System.out.println("Sacar(pop)");
                    Sacar();

                    break;
                case 3:
                    System.out.println("Vaciar Pila");
                    Vaciar_Pila();

                    break;
                case 4:
                    System.out.println("Terminar");

                    break;

            }

        }

    }
}
