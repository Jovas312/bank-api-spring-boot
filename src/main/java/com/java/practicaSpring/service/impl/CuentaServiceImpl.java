package com.java.practicaSpring.service.impl;

import com.java.practicaSpring.entity.Cuenta;
import com.java.practicaSpring.repository.CuentaRepository;
import com.java.practicaSpring.service.CuentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class CuentaServiceImpl implements CuentaService {

    @Autowired
    private CuentaRepository cuentaRepository;

    @Override
    public Cuenta saveCuenta(Cuenta cuenta) {
        if (cuenta.getSaldo() == null || cuenta.getSaldo().compareTo(BigDecimal.ZERO) < 0) {
            cuenta.setSaldo(BigDecimal.ZERO);
            //throw new IllegalArgumentException("El saldo inicial no puede ser menor a 0");
        }
        if (cuentaRepository.existsByNumeroCuenta(cuenta.getNumeroCuenta())) {
            throw new IllegalArgumentException("El numero cuenta ya existe");
        }

        cuenta.setFecha(LocalDateTime.now());

        return cuentaRepository.save(cuenta);
    }

    @Override
    public Cuenta findCuentaByNumeroCuenta(String numeroCuenta) {
        Cuenta cuenta = cuentaRepository.findByNumeroCuenta(numeroCuenta).orElseThrow(() -> new IllegalArgumentException("El numero cuenta no existe"));
        return cuenta;
    }

    @Override
    public List<Cuenta> findAllCuentas() {
        return cuentaRepository.findAll();
    }

    @Override
    @Transactional
    public Cuenta deposit(String numeroCuenta, BigDecimal monto) {
        Cuenta cuenta = cuentaRepository.findByNumeroCuenta(numeroCuenta).orElseThrow(() -> new IllegalArgumentException("El numero cuenta no existe"));

        if (monto.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El monto no puede ser menor que 0");
        }

        cuenta.setSaldo(cuenta.getSaldo().add(monto));

        return cuentaRepository.save(cuenta);
    }

    @Override
    @Transactional
    public Cuenta retiro(String numeroCuenta, BigDecimal monto) {
        Cuenta cuenta = cuentaRepository.findByNumeroCuenta(numeroCuenta).orElseThrow(() -> new IllegalArgumentException("El numero cuenta no existe"));

        if (monto.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El monto no puede ser menor que 0");
        }
        if (cuenta.getSaldo().compareTo(monto) < 0) {
            throw new IllegalArgumentException("Saldo insuficiente");
        }

        cuenta.setSaldo(cuenta.getSaldo().subtract(monto));

        return cuentaRepository.save(cuenta);

    }
}
