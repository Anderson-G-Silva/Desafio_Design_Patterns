package dio.Desafio_Design_Patterns;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Projeto Spring Boot criado pelo Spring Initializr.
 * Módulos selecionados
 * Spring Web
 * Spring data JPA
 * H2 DataBase
 * OpenFeign
 *
 * Original @author falvojr
 * @author Anderson-G-Silva
 */
@EnableFeignClients // habilitação OpenFeign
@SpringBootApplication
public class DesafioDesignPatternsApplication {

	public static void main(String[] args) {

        SpringApplication.run(DesafioDesignPatternsApplication.class, args);
	}

}   
