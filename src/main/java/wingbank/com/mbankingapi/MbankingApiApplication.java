package wingbank.com.mbankingapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import wingbank.com.mbankingapi.basic.BaseJpaRepository;
import wingbank.com.mbankingapi.basic.BaseJpaRepositoryImpl;

@EnableJpaRepositories(repositoryBaseClass = BaseJpaRepositoryImpl.class)
@SpringBootApplication
public class MbankingApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(MbankingApiApplication.class, args);
    }

}
