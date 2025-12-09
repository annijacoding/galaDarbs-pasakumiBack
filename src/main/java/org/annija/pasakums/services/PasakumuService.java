package org.annija.pasakums.services;

import org.annija.pasakums.models.PasakumiModel;
import org.annija.pasakums.models.UserDTO;
import org.annija.pasakums.models.UserModel;
import org.annija.pasakums.repositories.PasakumuRepository;
import org.annija.pasakums.repositories.UserRepository;
import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class PasakumuService {

    private final PasakumuRepository pasakumuRepository;
    private final UserRepository userRepository;

    public Long createPasakumu(Long userId) {
        UserModel user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userId));

        PasakumiModel pasakumi = new PasakumiModel();
        pasakumi.setUser(user);

        PasakumiModel savedPasakumi = pasakumuRepository.save(pasakumi);
        return savedPasakumi.getId();
    }

    public UserDTO compareNumbers(PasakumiModel pasakumiModel) {
        // Save the pasakumi
        PasakumiModel savedPasakumi = pasakumuRepository.save(pasakumiModel);

        // Return the user information
        UserDTO userDTO = new UserDTO();
        userDTO.setId(savedPasakumi.getUser().getId());
        return userDTO;
    }

}
