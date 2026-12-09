package se.iths.noah.databaserlabboration3jpa;

import org.hibernate.exception.SQLGrammarException;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import se.iths.noah.databaserlabboration3jpa.model.Person;
import se.iths.noah.databaserlabboration3jpa.repository.PersonRepository;

import java.time.LocalDate;
import java.util.List;

@SpringBootApplication
public class DatabaserLabboration3JpaApplication implements CommandLineRunner {
    public final PersonRepository personRepository;

    public DatabaserLabboration3JpaApplication(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(DatabaserLabboration3JpaApplication.class, args);
    }

    @Override
    public void run(String... args) throws SQLGrammarException {
        boolean working = true;

        while (working) {
            IO.println("What do you want to do? \n 1. Add a person \n 2. List all persons \n 3. Exit");


            switch (IO.readln("Enter your choice: ")) {
                case "1":
                    String firstName = IO.readln("First name: ");
                    String lastName = IO.readln("Last name: ");
                    LocalDate dob = LocalDate.parse(IO.readln("Date of birth (yyyy-mm-dd): "));
                    Double income = Double.parseDouble(IO.readln("Income: "));
                    Person person = new Person(firstName, lastName, dob, income);
                    personRepository.save(person);
                    break;
                case "2":
                    List<Person> persons = personRepository.findAll();
                    for (Person p : persons) {
                        IO.println(p.toString());
                    }
                    break;
                case "3":
                    working = false;
                    break;
                default:
                    IO.println("Invalid choice");
            }
        }

    }

}
