package com.hoseapp.service;

import com.hoseapp.model.*;
import com.hoseapp.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class HoseService {

    private final HoseSizeRepository hoseSizeRepo;
    private final SearchLogRepository searchLogRepo;

    public SearchResult findByMm(BigDecimal mm) {
        // Nivel 1: busca por intervalo exato
        List<HoseSize> exact = hoseSizeRepo.findByMmRange(mm);
        boolean isExact = !exact.isEmpty();

        // Nivel 2: fallback por proximidade
        List<HoseSize> results = isExact ? exact
                                         : hoseSizeRepo.findClosest(mm);

        // Registrar busca no log
        SearchLog log = new SearchLog();
        log.setMmSearched(mm);
        log.setResultFound(!results.isEmpty());
        searchLogRepo.save(log);

        return new SearchResult(results, isExact, !results.isEmpty());
    }

    public List<HoseSize> getAllSizes() {
        return hoseSizeRepo.findAllOrderedBySize();
    }
}
