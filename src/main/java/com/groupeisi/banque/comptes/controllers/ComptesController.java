package com.groupeisi.banque.comptes.controllers;

import com.groupeisi.banque.comptes.dto.ComptesDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ComptesController {

    @GetMapping("/")
    public ResponseEntity<ComptesDto> index(){
        return new ResponseEntity<>(ComptesDto.builder()
                .id("0001")
                .firstName("John")
                .lastName("Doe")
                .build(), HttpStatus.OK);
    }
}
