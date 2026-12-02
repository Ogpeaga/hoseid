package com.hoseapp.model;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "search_log")
public class SearchLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "mm_searched", precision = 6, scale = 2)
    private BigDecimal mmSearched;

    @Column(name = "result_found")
    private Boolean resultFound;

    @Column(name = "searched_at")
    private LocalDateTime searchedAt = LocalDateTime.now();
}
