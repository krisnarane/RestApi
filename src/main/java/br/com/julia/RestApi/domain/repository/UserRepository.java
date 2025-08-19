package br.com.julia.RestApi.domain.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.julia.RestApi.domain.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByAccountNumber(String accountNumber);
    
}
