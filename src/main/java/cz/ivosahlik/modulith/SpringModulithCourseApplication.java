package cz.ivosahlik.modulith;

import cz.ivosahlik.modulith.config.ModulithRegister;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ImportRuntimeHints;

@ImportRuntimeHints(ModulithRegister.class)
@SpringBootApplication
public class SpringModulithCourseApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringModulithCourseApplication.class, args);
    }

}
