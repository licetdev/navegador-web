package com.licetdev.app;

public class App {

    public static void main(String[] args) {
        Pagina navegar = new Pagina("home.com");

        System.out.println("Inicio del navegador");
        navegar.accederPagina();

        // AQUÍ SE VISITAN LAS NUEVAS PÁGINAS
        System.out.println("\nPagina visitada:  a.com");
        navegar.navegarAdelante("a.com");
        navegar.accederPagina();

        System.out.println("\nPagina visitada:  b.com");
        navegar.navegarAdelante("b.com");
        navegar.accederPagina();

        System.out.println("\nPagina visitada:  c.com");
        navegar.navegarAdelante("c.com");
        navegar.accederPagina();

        // NAVEGAR ATRAS
        System.out.println("\nNavegar atras");
        if (navegar.navegarAtras()) {
            System.out.println("Se ha navegado atras. ");
            navegar.accederPagina();
        } else {
            System.out.println("No hay paginas atras.");
        }

        // NAVEGAR ATRÁS OTRA VEZ
        System.out.println("\nNavegar atras");
        if (navegar.navegarAtras()) {
            System.out.println("Se ha navegado atras. ");
            navegar.accederPagina();
        } else {
            System.out.println("No hay paginas atras.");
        }

        // NAVEGAR ADELANTE
        System.out.println("\nNavegar adelante");
        if (navegar.navegarAdelante(null)) {
            System.out.println("Se ha navegado adelante.");
            navegar.accederPagina();
        } else {
            System.out.println("No hay páginas adelante.");
        }

    }
}