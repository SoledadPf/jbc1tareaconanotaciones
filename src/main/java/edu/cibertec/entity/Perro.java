package edu.cibertec.entity;

import org.springframework.stereotype.Component;

@Component("perro")
public class Perro implements Animal {
    @Override
    public void comer() {
        System.out.println("El perro está comiendo.");
    }
    @Override
    public String emitirSonido() {
        String s = "¡Guau guau!";
        System.out.println(s);
        return s;
    }
}
