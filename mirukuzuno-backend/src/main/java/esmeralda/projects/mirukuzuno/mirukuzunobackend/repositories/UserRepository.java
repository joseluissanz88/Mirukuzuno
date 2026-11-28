package esmeralda.projects.mirukuzuno.mirukuzunobackend.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.User;

public interface UserRepository extends JpaRepository<User, Long>{//interface

	public Optional<User> findByEmail(String email);
	
}//interface
