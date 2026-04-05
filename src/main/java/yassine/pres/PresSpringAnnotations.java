package yassine.pres;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import yassine.metier.IMetier;

public class PresSpringAnnotations {
    public static void main(String[] args) {
        ApplicationContext applicationContext =
                new AnnotationConfigApplicationContext("yassine");
        IMetier metier = applicationContext.getBean(IMetier.class);
        System.out.println("Res = "+metier.calcul());

    }
}

