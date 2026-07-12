package com.traincote.claimprocessingsystem.service;

import com.traincote.claimprocessingsystem.entity.User;

import java.util.List;

public interface CustomerService {

    List<User> getAllCustomers();

    User getCustomerById(Long id);

    void deleteCustomer(Long id);

}
