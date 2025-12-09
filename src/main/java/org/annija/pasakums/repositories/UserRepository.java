package org.annija.pasakums.repositories;

import java.util.Optional;

import org.annija.pasakums.models.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<UserModel, Long> {

    Optional<UserModel> findByUsernameAndPassword(String username, String password);

}
