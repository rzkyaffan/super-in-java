package com.superin;

//this.name akan mengakses atribut di kelas ini kalu memang ada

//this.name akan mengakses kelas Hero (induknya) kalo memang tidak ada atribut name di kelas ini

//super.name akan SELALU mengakses atribut di class Hero (induk/superclass)

//Aturan di atas juga berlaku untuk method


public class HeroStrength extends Hero{
    String name = "Class Strength";

    void show(){
        System.out.println("Ini adalah: " + this.name); /* Semisal ini diganti super.name; 
        Dia akan mengambil name dari class Hero */

        this.dummyMethod();
    }

    void showSuper(){
        System.out.println("Ini adalah: " + super.name);
        super.dummyMethod();
    }

    void dummyMethod(){
        System.out.println("Method ini ada di subclass method");
    }
}
