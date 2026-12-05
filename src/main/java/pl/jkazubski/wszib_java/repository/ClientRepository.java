package pl.jkazubski.wszib_java.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.jkazubski.wszib_java.model.Client;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
