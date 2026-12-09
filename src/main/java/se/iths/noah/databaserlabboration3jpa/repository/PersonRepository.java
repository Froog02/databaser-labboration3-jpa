package se.iths.noah.databaserlabboration3jpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import se.iths.noah.databaserlabboration3jpa.model.Person;

@Repository
public interface PersonRepository extends JpaRepository<Person, Long> {
}
