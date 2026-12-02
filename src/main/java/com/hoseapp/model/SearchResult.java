package com.hoseapp.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * DTO com o resultado de uma busca de bitola: a lista de mangueiras
 * encontradas (match exato ou as mais proximas), se foi match exato
 * e se algo foi encontrado.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SearchResult {

    private List<HoseSize> hoses;
    private boolean exactMatch;
    private boolean found;
}
