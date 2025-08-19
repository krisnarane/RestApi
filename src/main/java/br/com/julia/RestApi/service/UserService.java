package br.com.julia.RestApi.service;

import br.com.julia.RestApi.domain.model.User;
// não expo-õe diretamente a implementação do serviço
public interface UserService {
    User findById(Long id);

    User create(User userToCreate);
}
