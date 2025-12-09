package org.annija.pasakums.services;

import java.util.Optional;

import org.annija.pasakums.models.UserModel;
import org.annija.pasakums.repositories.UserRepository;
// import org.annija.pasakums.repositories.RepositoryInterface;
import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class UserService {

    private final UserRepository repository;

    public long getUserByUsernameAndPassword(String username, String password) {
        Optional<UserModel> user = repository.findByUsernameAndPassword(username, password);
        return user.map(UserModel::getId).orElse(-1L);
    }

    public int addUser(UserModel user) {
        UserModel savedUser = repository.save(user);
        return Math.toIntExact(savedUser.getId());
    }

    public UserModel getUserById(long id) {
        Optional<UserModel> user = repository.findById(id);
        return user.orElse(null);
    }

    public void deleteUser(long id) {
        repository.deleteById(id);
    }

    public void updateUser(UserModel user) {
        repository.save(user);
    }

    // private final UserRepository userRepository;

    // public UserModel getUserById(Long id) {
    // return userRepository.findById(id).orElse(null);
    // }

}
