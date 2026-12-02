package com.groupeisi.banque.comptes.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class ComptesDto {
    private Long id;
    private String firstName;
    private String lastName;
}
