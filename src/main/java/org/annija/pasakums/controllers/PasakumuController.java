package org.annija.pasakums.controllers;

import org.annija.pasakums.models.PasakumiModel;
import org.annija.pasakums.models.UserDTO;
import org.annija.pasakums.services.PasakumuService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1")
public class PasakumuController {

    private final PasakumuService pasakumuService;

    @PostMapping("/pasakumi/pievienot/{userId}")
    public ResponseEntity<Long> createPasakumu(@PathVariable Long userId) {
        Long pasakumuId = pasakumuService.createPasakumu(userId);
        return new ResponseEntity<>(pasakumuId, HttpStatus.CREATED);
    }

    @PostMapping("/pasakumi/check")
    public ResponseEntity<UserDTO> compareNumbers(@RequestBody PasakumiModel pasakumiModel) {
        UserDTO result = pasakumuService.compareNumbers(pasakumiModel);
        return new ResponseEntity<>(result, HttpStatus.OK);
    }

}
