package dio.Desafio_Design_Patterns.service;

import dio.Desafio_Design_Patterns.model.Customer;

/**
 * Interface que define o padrão <b>Strategy</b> no domínio de cliente. Com
 * isso, se necessário, podemos ter multiplas implementações dessa mesma
 * interface.
 * Original @author falvojr
 * @author Anderson-G-Silva
 */

public interface CustomerService {
    Iterable<Customer> findAll();
    Customer findById(Long id);
    void addCustommer(Customer customer);
    void updateCustomer (Long id, Customer customer);
    void deleteCustomer (Long id);
}
