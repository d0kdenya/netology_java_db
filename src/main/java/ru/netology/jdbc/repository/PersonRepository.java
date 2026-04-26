package ru.netology.jdbc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.netology.jdbc.model.Person;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person, Long> {

	@Query("SELECT p FROM Person p WHERE p.cityOfLiving = :city")
	List<Person> findByCityOfLiving(@Param("city") String city);

	@Query("SELECT p FROM Person p WHERE p.age < :age ORDER BY p.age ASC")
	List<Person> findByAgeLessThanOrderByAgeAsc(@Param("age") Integer age);

	@Query("SELECT p FROM Person p WHERE p.name = :name AND p.surname = :surname")
	Optional<Person> findByNameAndSurname(@Param("name") String name, @Param("surname") String surname);
}
