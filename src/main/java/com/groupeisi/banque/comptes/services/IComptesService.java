package com.groupeisi.banque.comptes.services;

import com.groupeisi.banque.comptes.dto.ComptesDto;
import com.groupeisi.banque.comptes.exception.EntityNotFoundException;
import com.groupeisi.banque.comptes.exception.RequestException;

import java.util.List;

public interface IComptesService {
    ComptesDto getCompteById(Long id) throws EntityNotFoundException;
    List<ComptesDto> getAllComptes();
    ComptesDto createCompte(ComptesDto compte) throws RequestException;
    ComptesDto updateCompte(Long id, ComptesDto compte) throws EntityNotFoundException, RequestException;
    void deleteCompte(Long id) throws EntityNotFoundException;
}
