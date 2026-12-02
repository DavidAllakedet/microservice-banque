package com.groupeisi.banque.comptes.controllers;

import com.groupeisi.banque.comptes.dto.ComptesDto;
import com.groupeisi.banque.comptes.services.IComptesService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/comptes")
public class ComptesController {

    private final IComptesService comptesService;

    public ComptesController(IComptesService comptesService) {
        this.comptesService = comptesService;
    }

    @GetMapping
    public ResponseEntity<ComptesDto> index(){
        return new ResponseEntity<>(ComptesDto.builder()
                .id(1L)
                .firstName("John")
                .lastName("Doe")
                .build(), HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<ComptesDto> getCompteById(@PathVariable("id") Long id) {
        return new ResponseEntity<>(comptesService.getCompteById(id), HttpStatus.OK);
    }
}
