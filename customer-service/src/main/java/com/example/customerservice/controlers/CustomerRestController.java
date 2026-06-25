package com.example.customerservice.controlers;

import com.example.customerservice.entities.Customer;
import com.example.customerservice.services.CustomerService;
import jakarta.ws.rs.GET;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping
public class CustomerRestController {
    private CustomerService customerService;

    @GetMapping("/customers")
    public List<Customer> getAllCustomers(){
        return customerService.getAllCustomers();
    }
    @GetMapping("/customers/{id}")
    public Customer findById(@PathVariable Long id){
        return customerService.findById(id);
    }
    @PostMapping("/customer")
    public Customer saveCustomer(@RequestBody Customer customer){
        return customerService.saveCustomer(customer);
    }

}
