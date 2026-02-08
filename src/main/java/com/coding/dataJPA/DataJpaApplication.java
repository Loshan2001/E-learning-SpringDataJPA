package com.coding.dataJPA;

import com.coding.dataJPA.model.Author;
import com.coding.dataJPA.repository.AuthorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDateTime;

@SpringBootApplication
public class DataJpaApplication {

	public static void main(String[] args) {

        SpringApplication.run(DataJpaApplication.class, args);
	}

//    @Bean
    public CommandLineRunner commandLineRunner(AuthorRepository repository){
        return args -> {
            var author = Author.builder()
                    .firstName("loshan")
                    .lastName("saravanan")
                    .age(24)
                    .email("loshansp2001@gmail.com")
                    .createdAt(LocalDateTime.now())
                    .build();
            repository.save(author);
        };
    }

}
