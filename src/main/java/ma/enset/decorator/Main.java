package ma.enset.decorator;

import ma.enset.decorator.components.Boisson;
import ma.enset.decorator.components.Expresso;
import ma.enset.decorator.components.Sumatra;

public class Main {

    public static void main(String[] args) {
        Boisson boisson = new Sumatra();
        System.out.println(boisson.getDescription() + " : " + boisson.cout() + " DH");

        boisson = new Expresso();
        System.out.println(boisson.getDescription() + " : " + boisson.cout() + " DH");

        // On decore un decorateur : empilement dynamique des responsabilites
        boisson = new ChocolatDecorator(boisson);
        System.out.println(boisson.getDescription() + " : " + boisson.cout() + " DH");

        boisson = new CaramelDecorator(boisson);
        System.out.println(boisson.getDescription() + " : " + boisson.cout() + " DH");
    }
}
