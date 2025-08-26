package com.estm;



import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.util.Arrays;

/**
 * Classe principale de l'application Spring Boot pour le système de réservation de salles
 * Annotations principales :
 * - @SpringBootApplication : Combine @Configuration, @EnableAutoConfiguration, @ComponentScan
 * - @EntityScan : Spécifie le package où scanner les entités JPA
 * - @EnableJpaRepositories : Active et configure les repositories JPA
 * - @EnableJpaAuditing : Active l'auditing JPA (createdDate, lastModifiedDate)
 * - @EnableAsync : Active les appels asynchrones
 * - @EnableScheduling : Active les tâches planifiées
 */
@SpringBootApplication(
        scanBasePackages = {
             }
)

@EnableJpaRepositories
@EnableJpaAuditing
@EnableAsync
@EnableScheduling
public class Application {

    /**
     * Point d'entrée principal de l'application Spring Boot
     * @param args Arguments de la ligne de commande
     */
    public static void main(String[] args) {
        SpringApplication application = new SpringApplication(Application.class);



        // Lancement de l'application
        application.run(args);
    }}



