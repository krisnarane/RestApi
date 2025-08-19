package br.com.julia.RestApi.service.impl;

import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;

import br.com.julia.RestApi.domain.model.User;
import br.com.julia.RestApi.domain.repository.UserRepository;
import br.com.julia.RestApi.service.UserService;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    // injeção de dependencia
    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User findById(Long id) {
       return userRepository.findById(id).orElseThrow(NoSuchElementException::new);
    }

    @Override
    public User create(User userToCreate) {
       if (userRepository.existsByAccountNumber(userToCreate.getAccount().getNumber())) {
            throw new IllegalArgumentException("This Account number already exists.");
        }
        return userRepository.save(userToCreate);
    }
    
}
