package esmeralda.projects.mirukuzuno.mirukuzunobackend.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import esmeralda.projects.mirukuzuno.mirukuzunobackend.entities.Config;

public interface ConfigRepository extends JpaRepository<Config, Long> {

	public Optional<Config> findByKey(String key);
	public void deleteByKey(String key);
	
	
	
}
