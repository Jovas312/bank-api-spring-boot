package com.java.practicaSpring.controller;

import com.java.practicaSpring.entity.Cuenta;
import com.java.practicaSpring.service.CuentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/cuentas")
public class CuentaController {

    @Autowired
    private CuentaService cuentaService;

    @PostMapping("/crear")
    public Cuenta crearCuenta(@RequestBody Cuenta cuenta){
        return cuentaService.saveCuenta(cuenta);
    }

    @GetMapping("/buscarporcuenta/{numeroCuenta}")
    public ResponseEntity<?> buscarPorCuenta(@PathVariable String numeroCuenta){
        return ResponseEntity.ok(cuentaService.findCuentaByNumeroCuenta(numeroCuenta));
    }

    @GetMapping("/buscartodo")
    public List<Cuenta> buscarTodo(){
        return cuentaService.findAllCuentas();
    }

    @PostMapping("/depositar/{numeroCuenta}/{monto}")
    public Cuenta depositarCuenta(@PathVariable String numeroCuenta, @PathVariable BigDecimal monto){
        return cuentaService.deposit(numeroCuenta, monto);
    }

    @PostMapping("/retirar/{numeroCuenta}/{monto}")
    public Cuenta retirarCuenta(@PathVariable String numeroCuenta, @PathVariable BigDecimal monto){
        return cuentaService.retiro(numeroCuenta, monto);
    }


}
