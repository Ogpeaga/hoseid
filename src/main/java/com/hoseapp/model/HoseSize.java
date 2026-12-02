package com.hoseapp.model;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "hose_size")
public class HoseSize {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fraction;         // ex.: "3/8"

    @Column(name = "dash_size")
    private String dashSize;         // ex.: "-6"

    @Column(name = "mm_nominal", precision = 6, scale = 2)
    private BigDecimal mmNominal;    // ex.: 9.5

    @Column(name = "mm_min", precision = 6, scale = 2)
    private BigDecimal mmMin;

    @Column(name = "mm_max", precision = 6, scale = 2)
    private BigDecimal mmMax;

    private String description;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}
