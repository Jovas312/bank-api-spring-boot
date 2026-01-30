package com.java.practicaSpring.service;

import com.java.practicaSpring.entity.Cuenta;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface CuentaService {
    Cuenta saveCuenta(Cuenta cuenta);

    Cuenta findCuentaByNumeroCuenta(String numeroCuenta);

    List<Cuenta> findAllCuentas();

    Cuenta deposit(String numeroCuenta, BigDecimal monto);

    Cuenta retiro(String numeroCuenta, BigDecimal monto);

}
