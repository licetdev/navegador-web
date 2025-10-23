package com.licetdev.app;

import java.util.Stack;

public class Pagina {
    private String paginaActual;
    private Stack<String> atras;
    private Stack<String> adelante;

    

    public Pagina(String paginaInicial) {
        paginaActual = paginaInicial;
        atras = new Stack<>();
        adelante = new Stack<>();
        
    }

    public boolean navegarAdelante(String nuevaPagina) {
        
        // AL PARECER A UNA NUEVA PAGINA, SE TOMA COMO VISITAR OTRA PÁGINA
        if (nuevaPagina != null && !nuevaPagina.isEmpty()) {
            // AQUÍ SE GUARDA LA PÁGINA ACTUAL EN "ATRAS" ANTES DE CAMBIAR
            if (paginaActual != null) {
                atras.push(paginaActual);
            }
            // AL VISITAR UNA NUEVA PÁGINA SE LIMPIA EL HISTORIAL DE LA PILA "ADELANTE"
            adelante.clear();
            paginaActual = nuevaPagina;
            return true;
        }

        // SI NO SE PASA NUEVA PÁGINA, SE INTENTA AVANZAR USANDO LA PILA "ADELANTE"
        if (adelante.isEmpty()) {
            return false;
        } else {
            atras.push(paginaActual);
            paginaActual = adelante.pop();
            return true;
        }
    }

    public boolean navegarAtras() {
        if (atras.isEmpty()) {
            return false;
        } else {
            adelante.push(paginaActual);
            paginaActual = atras.pop();
            return true;
        }
    }

    public String accederPagina() {

        // MUESTRA LA INFORMACIÓN DE LA PÁGINA ACTUAL
        String mostrarPaginaActual = "Pagina actual: " + paginaActual;
        System.out.println(mostrarPaginaActual);
        return paginaActual;
    }


}