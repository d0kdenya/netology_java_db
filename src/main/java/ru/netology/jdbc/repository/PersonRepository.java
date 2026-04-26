package ru.netology.jdbc.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import ru.netology.jdbc.model.Person;

import java.util.List;

@Repository
public class PersonRepository {

	@PersistenceContext
	private EntityManager entityManager;

	public List<Person> getPersonsByCity(String city) {
		return entityManager.createQuery("select p from Person p", Person.class)
				.getResultList()
				.stream()
				.filter(p -> city.equals(p.getCityOfLiving()))
				.toList();
	}
}
