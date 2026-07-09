package com.example.quan_ly_khach_hang_crud.service;

import com.example.quan_ly_khach_hang_crud.entity.Customer;

import java.util.List;

public interface CustomerService {
    List<Customer> findAll();
    void save(Customer customer);
    Customer findById(int id);
    void update(int id, Customer customer);
    void remove(int id);
}
