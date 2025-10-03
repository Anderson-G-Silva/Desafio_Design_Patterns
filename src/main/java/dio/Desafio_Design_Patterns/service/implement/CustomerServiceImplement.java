package dio.Desafio_Design_Patterns.service.implement;

import dio.Desafio_Design_Patterns.model.Address;
import dio.Desafio_Design_Patterns.model.Customer;
import dio.Desafio_Design_Patterns.repository.AddressRepository;
import dio.Desafio_Design_Patterns.repository.CustomerRepository;
import dio.Desafio_Design_Patterns.service.CustomerService;
import dio.Desafio_Design_Patterns.service.ViaCepService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Implementação da <b>Strategy</b> {@link ClienteService}, a qual pode ser
 * injetada pelo Spring (via {@link Autowired}). Com isso, como essa classe é um
 * {@link Service}, ela será tratada como um <b>Singleton</b>.
 *
 * Original @author falvojr
 * @author Anderson-G-Silva
 */

@Service
public class CustomerServiceImplement implements CustomerService {
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private AddressRepository addressRepository;
    @Autowired
    private ViaCepService viaCepService;

    @Override
    public Iterable<Customer> findAll() {
        return customerRepository.findAll();
    }

    @Override
    public Customer findById(Long id) {
        Optional<Customer> customer = customerRepository.findById(id);
        return customer.get();
    }

    @Override
    public void addCustommer(Customer customer) {
        SaveCustomer(customer);

    }

       @Override
    public void updateCustomer(Long id, Customer customer) {
        Optional<Customer> customerDb = customerRepository.findById(id);
        if (customerDb.isPresent()){
            SaveCustomer(customer);
        }

    }

    @Override
    public void deleteCustomer(Long id) {
        customerRepository.deleteById(id);
    }

    private void SaveCustomer(Customer customer) {
        String cep = customer.getAddress().getCep();
        Address address = addressRepository.findById(cep).orElseGet(() -> {
            Address NewAddress = viaCepService.checkCep(cep);
            addressRepository.save(NewAddress);
            return NewAddress;
        });
        customer.setAddress(address);
        customerRepository.save(customer);

    }
}
