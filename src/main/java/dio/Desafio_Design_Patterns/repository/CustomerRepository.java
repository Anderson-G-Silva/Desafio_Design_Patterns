package dio.Desafio_Design_Patterns.repository;

import dio.Desafio_Design_Patterns.model.Customer;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends CrudRepository <Customer, Long>{
}
