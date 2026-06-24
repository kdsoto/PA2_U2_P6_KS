package com.uce.edu.ec;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.uce.edu.ec.taller.application.service.CuentaService;
import com.uce.edu.ec.taller.application.service.TransferenciaService;
import com.uce.edu.ec.taller.domain.model.Cuenta;
import com.uce.edu.ec.taller.domain.model.Transferencia;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        CuentaService cuentaService;

        @Inject
        TransferenciaService transferenciaService;

        @Override
        public int run(String... args) throws Exception {

            try {

                // ========= CREAR CUENTA 1 =========
                Cuenta cuenta1 = new Cuenta();
                cuenta1.setNombre("Juan");
                cuenta1.setApellido("Perez");
                cuenta1.setNumeroCuenta(1);
                cuenta1.setSaldo(new BigDecimal("1500"));

                cuentaService.crearCuenta(cuenta1);

                // ========= CREAR CUENTA 2 =========
                Cuenta cuenta2 = new Cuenta();
                cuenta2.setNombre("Maria");
                cuenta2.setApellido("Lopez");
                cuenta2.setNumeroCuenta(2);
                cuenta2.setSaldo(new BigDecimal("800"));

                cuentaService.crearCuenta(cuenta2);

                System.out.println("=================================");
                System.out.println("CUENTAS CREADAS");
                System.out.println(cuenta1);
                System.out.println(cuenta2);

                // ========= TRANSFERENCIA =========
                Transferencia transferencia = new Transferencia();
                transferencia.setMonto(new BigDecimal("250"));
                transferencia.setFecha(LocalDate.now());
                transferencia.setCuentaOrigen(cuenta1);
                transferencia.setCuentaDestino(cuenta2);

                transferenciaService.realizarTransferencia(transferencia);

                System.out.println("=================================");
                System.out.println("TRANSFERENCIA REGISTRADA");
                System.out.println(transferencia);

                System.out.println("=================================");
                System.out.println("SALDOS FINALES");

                Cuenta cuentaActualizada1 = cuentaService.buscarPorNumeroCuenta(1);
                Cuenta cuentaActualizada2 = cuentaService.buscarPorNumeroCuenta(2);

                System.out.println("Saldo cuenta origen: " + cuentaActualizada1.getSaldo());
                System.out.println("Saldo cuenta destino: " + cuentaActualizada2.getSaldo());

            } catch (Exception e) {

                System.out.println("--------------------------------");
                System.out.println("ERROR: " + e.getMessage());

            }

            return 0;
        }

    }

}