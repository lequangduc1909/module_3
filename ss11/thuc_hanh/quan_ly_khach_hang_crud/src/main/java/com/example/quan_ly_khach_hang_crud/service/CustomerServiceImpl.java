package com.example.quan_ly_khach_hang_crud.service;

import com.example.quan_ly_khach_hang_crud.entity.Customer;

import java.util.ArrayList;
import java.util.List;

public class CustomerServiceImpl implements CustomerService{
    private static final List<Customer> customers;

    static {
        customers = new ArrayList<>();
        customers.add(new Customer(1, "Đức", "duc199@gmail.com", "Da Nang"));
        customers.add(new Customer(2, "Nam", "nam1602@gmail.com", "Bac Giang"));
        customers.add(new Customer(3, "Hương", "huong0110@gmail.com", "Vung Tau"));
        customers.add(new Customer(4, "Thủy", "thuy0412@gmail.com", "Ha Noi"));
        customers.add(new Customer(5, "Phúc", "phucsaigon1505@gmail.com", "HCMC"));
    }

    @Override
    public List<Customer> findAll() {
        return customers;
    }

    @Override
    public void save(Customer customer) {
        customers.add(customer);

    }

    @Override
    public Customer findById(int id) {
        for (Customer customer: customers){
            if (customer.getId() == id){
                return customer;
            }
        }
        return null;
    }

    @Override
    public void update(int id, Customer customer) {
        for (int i=0; i< customers.size();i++){
            if (customers.get(i).getId() == id){
                customers.set(i, customer);
            }
        }
    }

    @Override
    public void remove(int id) {
        customers.removeIf(customer -> customer.getId() == id);
    }
}
