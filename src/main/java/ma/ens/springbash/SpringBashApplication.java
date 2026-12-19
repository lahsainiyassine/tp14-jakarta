package ma.ens.springbash;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@SpringBootApplication
public class SpringBashApplication {
    public static void main(String[] args) {
        SpringApplication.run(SpringBashApplication.class, args);
    }
}

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
class DeploymentNote {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String serviceName;
    private String version;
}

interface DeploymentNoteRepository extends JpaRepository<DeploymentNote, Long> {}

@RestController
@RequiredArgsConstructor
class DeploymentController {
    private final DeploymentNoteRepository repo;

    @GetMapping("/")
    public Map<String, Object> status() {
        return Map.of(
                "application", "ens-springbash",
                "tp", "TP 14 Jakarta EE - Automatisation Bash",
                "port", 8085,
                "status", "RUNNING"
        );
    }

    @GetMapping("/api/notes")
    public List<DeploymentNote> all() {
        return repo.findAll();
    }

    @PostMapping("/api/notes")
    public DeploymentNote create(@RequestBody DeploymentNote note) {
        return repo.save(note);
    }
}
