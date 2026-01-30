package com.java.practicaSpring.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(uniqueConstraints = {
        @UniqueConstraint(columnNames = "numero_cuenta")
})
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Cuenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cuentaId;

    @Column(name = "numero_cuenta", nullable = false)
    private String numeroCuenta;

    private String titular;

    private BigDecimal saldo;

    private LocalDateTime fecha;

}
