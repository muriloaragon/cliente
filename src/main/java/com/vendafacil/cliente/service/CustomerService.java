package com.vendafacil.cliente.service;

import com.vendafacil.cliente.model.Customer;
import com.vendafacil.cliente.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    public Customer save(Customer customer) {
        return customerRepository.save(customer);
    }

    public List<Customer> findAll() {
        return customerRepository.findAll();
    }

    public Optional<Customer> findById(Long id) {
        return customerRepository.findById(id);
    }

    public Customer update(Long id, Customer customerDetails) {
        return customerRepository.findById(id).map(customer -> {
            customer.setNome(customerDetails.getNome());
            customer.setEmail(customerDetails.getEmail());
            customer.setTelefone(customerDetails.getTelefone());
            customer.setEndereco(customerDetails.getEndereco());
            customer.setCidade(customerDetails.getCidade());
            customer.setEstado(customerDetails.getEstado());
            customer.setCep(customerDetails.getCep());
            return customerRepository.save(customer);
        }).orElse(null);
    }

    public void delete(Long id) {
        customerRepository.deleteById(id);
    }
}