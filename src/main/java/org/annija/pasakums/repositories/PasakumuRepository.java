package org.annija.pasakums.repositories;

import org.annija.pasakums.models.PasakumiModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PasakumuRepository extends JpaRepository<PasakumiModel, Long> {

    // Optional<UserModel> findByUsername(String name);

}
