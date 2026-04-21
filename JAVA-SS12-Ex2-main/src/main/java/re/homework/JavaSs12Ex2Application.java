package re.homework;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// - Validation dùng implementation vì cần runtime
// - Lombok dùng compileOnly + annotationProcessor
// - Không cần version vì Spring Boot đã quản lý sẵn

@SpringBootApplication
public class JavaSs12Ex2Application {

    public static void main(String[] args) {
        SpringApplication.run(JavaSs12Ex2Application.class, args);
    }

}
