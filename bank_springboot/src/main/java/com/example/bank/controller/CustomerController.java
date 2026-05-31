package com.example.bank.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.bank.entity.Customer;
import com.example.bank.service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    @Autowired
    private CustomerService service;

    @Operation(summary = "Add new customer")
    @PostMapping("/add")
    public Customer add(@RequestBody Customer c) {
        return service.save(c);
    }

    @Operation(summary = "Update customer")
    @PutMapping("/update")
    public Customer update(@RequestBody Customer c) {
        return service.update(c);
    }

    @Operation(summary = "Delete customer by ID")
    @DeleteMapping("/delete/{id}")
    public String delete(@Parameter(description = "Customer ID") @PathVariable Long id) {
        service.delete(id);
        return "Deleted";
    }

    @Operation(summary = "Get all customers (sorted)")
    @GetMapping("/all")
    public List<Customer> all() {
        return service.findAllSorted();
    }

    @Operation(summary = "Get customer by ID")
    @GetMapping("/{id}")
    public Customer get(@Parameter(description = "Customer ID") @PathVariable Long id) {
        return service.findById(id);
    }

    @Operation(summary = "Find customers by city")
    @GetMapping("/city/{city}")
    public List<Customer> byCity(@Parameter(description = "City name") @PathVariable String city) {
        return service.findByCity(city);
    }
}



/*
 * @RestController
 * 
 * @RequestMapping("/customers") public class CustomerController {
 * 
 * @Autowired private CustomerService service;
 * 
 * @PostMapping("/add") public Customer add(@RequestBody Customer c) { return
 * service.save(c); }
 * 
 * @PutMapping("/update") public Customer update(@RequestBody Customer c) {
 * return service.update(c); }
 * 
 * @DeleteMapping("/delete/{id}") public String delete(@PathVariable Long id) {
 * service.delete(id); return "Deleted"; }
 * 
 * @GetMapping("/all") public List<Customer> all() { return
 * service.findAllSorted(); }
 * 
 * @GetMapping("/{id}") public Customer get(@PathVariable Long id) { return
 * service.findById(id); }
 * 
 * @GetMapping("/city/{city}") public List<Customer> byCity(@PathVariable String
 * city) { return service.findByCity(city); } }
 */
