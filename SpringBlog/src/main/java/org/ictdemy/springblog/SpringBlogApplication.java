package org.ictdemy.springblog;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * @SpringBootApplication - hovoríme, že ide o Spring Boot appku
 * @EnableJPARepositories - aktivujeme JPA v našom projekte, aby sme mohli pracovať s databázou. Vďaka tejto anotácií Spring Boot automaticky začne hľadať triedy s anotáciou @Entity.
 *
 * POZOR
 * Keďže už máme aktívnu databázu, musíme ju spustiť (napr v XAMPP) pred spustením našej Spring boot aplikácie, lebo sa už bez nej naša aplikácia nespustí!!!
 */
@SpringBootApplication
@EnableJpaRepositories
public class SpringBlogApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringBlogApplication.class, args);
    }

}