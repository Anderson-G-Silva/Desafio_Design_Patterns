package dio.Desafio_Design_Patterns.repository;

import dio.Desafio_Design_Patterns.model.Banks;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BanksRepository extends CrudRepository<Banks, Integer> {
}
