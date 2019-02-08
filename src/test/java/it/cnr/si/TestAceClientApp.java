package it.cnr.si;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;


/**
 * Semplice classe main per potere avviare i test
 * La libreria e' giustamente sprovvista di un main proprio
 *
 * TODO @ComponentScan cerca le classi soltanto sotto lo stesso package della classe corrente
 * TODO dopo il refactoring ricordarsi di cambiare il package di questa classe a it.cnr.ace (o quello che sara')
 */
@SpringBootApplication
@ComponentScan
public class TestAceClientApp {

    private static final Logger log = LoggerFactory.getLogger(TestAceClientApp.class);

    public static void main() {
        String[] args = new String[0];
        SpringApplication app = new SpringApplication(TestAceClientApp.class);
        app.run(args);
    }
}
