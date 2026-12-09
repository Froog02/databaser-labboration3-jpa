package se.iths.noah.databaserlabboration3jpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.iths.noah.databaserlabboration3jpa.model.Person;

public interface PersonRepository extends JpaRepository<Person, Long> {
}
