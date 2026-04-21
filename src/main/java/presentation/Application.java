package presentation;

import metier.IMetier;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = {"dao", "metier"})
public class Application {
    public static void main(String[] args) {
        // Initialisation du contexte Spring via annotations
        AnnotationConfigApplicationContext context = 
                new AnnotationConfigApplicationContext(Application.class);

        // Récupération du bean Métier
        IMetier metier = context.getBean(IMetier.class);

        // Test
        System.out.println("------------------------------------");
        System.out.println("RESULTAT DU CALCUL : " + metier.calcul());
        System.out.println("------------------------------------");

        context.close();
    }
}
