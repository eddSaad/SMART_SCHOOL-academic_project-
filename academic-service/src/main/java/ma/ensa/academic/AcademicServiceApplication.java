package ma.ensa.academic;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class AcademicServiceApplication {
 public static void main(String[] args) {
  SpringApplication.run(AcademicServiceApplication.class, args); }
}
