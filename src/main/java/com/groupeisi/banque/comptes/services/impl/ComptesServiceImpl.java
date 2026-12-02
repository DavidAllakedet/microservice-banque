package com.groupeisi.banque.comptes.services.impl;

import com.groupeisi.banque.comptes.dto.ComptesDto;
import com.groupeisi.banque.comptes.exception.EntityNotFoundException;
import com.groupeisi.banque.comptes.exception.RequestException;
import com.groupeisi.banque.comptes.services.IComptesService;
import lombok.AllArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;

@Service
@AllArgsConstructor
public class ComptesServiceImpl implements IComptesService {
    MessageSource messageSource;

    @Override
    public ComptesDto getCompteById(Long id) throws EntityNotFoundException {
        if (id == 0) {
            throw new EntityNotFoundException(messageSource.getMessage("comptes.notfound", new Object[]{id},
                    Locale.getDefault()));
        }
        return ComptesDto.builder()
                .id(id)
                .firstName("John")
                .lastName("Doe")
                .build();
    }

    @Override
    public List<ComptesDto> getAllComptes() {
        return List.of();
    }

    @Override
    public ComptesDto createCompte(ComptesDto compte) throws RequestException {
        return null;
    }

    @Override
    public ComptesDto updateCompte(Long id, ComptesDto compte) throws EntityNotFoundException, RequestException {
        return null;
    }

    @Override
    public void deleteCompte(Long id) throws EntityNotFoundException {

    }
}
