package edu.cibertec.controller;

import edu.cibertec.config.AppConfig;
import edu.cibertec.service.AnimalService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Controller;

@Controller
public class MainController {
    public static void main(String[] args) {
        System.out.println("== Tarea: Spring Core (Anotaciones) - Valery Massiel Poma Flores ==");

        ApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);

        AnimalService service = ctx.getBean(AnimalService.class);

        service.alimentar();
        System.out.println("---");
        service.hacerSonido();

        ((AnnotationConfigApplicationContext) ctx).close();
    }
}
