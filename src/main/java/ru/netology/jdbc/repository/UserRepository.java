package ru.netology.jdbc.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import ru.netology.jdbc.model.User;

import java.util.List;

@Repository
public interface UserRepository extends MongoRepository<User, String> {

	List<User> findByName(String name);

	List<User> findByAge(int age);
}
