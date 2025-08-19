package br.com.julia.RestApi.controller;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import br.com.julia.RestApi.domain.model.User;
import br.com.julia.RestApi.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/users")
public class UserController {
    
    private final UserService userService;

    // injecao de dependencia
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{id}") 
    public ResponseEntity<User> findById(@PathVariable Long id) {
        var user = userService.findById(id);
        return ResponseEntity.ok(user);
    }

    @PostMapping
    public ResponseEntity<User> create(@RequestBody User userToCreate) {
        userService.create(userToCreate);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
        .path("/{ìd}")
        .buildAndExpand(userToCreate.getId())
        .toUri();
        return ResponseEntity.created(location).body(userToCreate);
    }
}
