package com.traincote.claimprocessingsystem.service.implementation;


import com.traincote.claimprocessingsystem.entity.User;
import com.traincote.claimprocessingsystem.enums.Role;
import com.traincote.claimprocessingsystem.exception.ResourceNotFoundException;
import com.traincote.claimprocessingsystem.repo.UserRepository;
import com.traincote.claimprocessingsystem.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public List<User> getAllCustomers() {

        return userRepository.findAll()
                .stream()
                .filter(user -> user.getRole() == Role.CUSTOMER)
                .collect(Collectors.toList());
    }

    @Override
    public User getCustomerById(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Customer Not Found"));

        if (user.getRole() != Role.CUSTOMER) {
            throw new ResourceNotFoundException("Customer Not Found");
        }

        return user;
    }

    @Override
    public void deleteCustomer(Long id) {

        User user = getCustomerById(id);

        userRepository.delete(user);
    }
}