package edu.cibertec.entity;

import org.springframework.stereotype.Component;

@Component("gato")
public class Gato implements Animal {
    @Override
    public void comer() {
        System.out.println("El gato está comiendo.");
    }
    @Override
    public String emitirSonido() {
        String s = "¡Miau!";
        System.out.println(s);
        return s;
    }
}
