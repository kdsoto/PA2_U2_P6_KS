package com.uce.edu.ec;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import com.uce.edu.ec.taller.application.service.CuentaService;
import com.uce.edu.ec.taller.application.service.TranferenciaService;
import com.uce.edu.ec.taller.domain.model.Cuenta;
import com.uce.edu.ec.taller.domain.model.Transferencia;
import io.quarkus.runtime.*;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private CuentaService cuentaService;

        @Inject
        private TranferenciaService transferenciaService;

        @Override
        public int run(String... args) throws Exception {

            Cuenta cuenta1 = new Cuenta();
            cuenta1.setNombre("Juan");
            cuenta1.setApellido("Perez");
            cuenta1.setNumeroCuenta(000000001);
            cuenta1.setSaldo(new BigDecimal("1500"));

            Cuenta cuenta2 = new Cuenta();
            cuenta2.setNombre("Maria");
            cuenta2.setApellido("Lopez");
            cuenta2.setNumeroCuenta(000000002);
            cuenta2.setSaldo(new BigDecimal("800"));

            this.cuentaService.crearCuenta(cuenta1);
            this.cuentaService.crearCuenta(cuenta2);

            Transferencia transferencia = new Transferencia();
            transferencia.setMonto(new BigDecimal("250"));
            transferencia.setFecha(LocalDate.now());

            transferencia.setCuentaOrigen(cuenta1);
            transferencia.setCuentaDestino(cuenta2);

            this.transferenciaService.realizarTransferencia(transferencia);

            cuenta1.setTransferenciasEnviadas(List.of(transferencia));
            cuenta2.setTransferenciasRecibidas(List.of(transferencia));

            System.out.println("Cuentas creadas exitosamente.");

            List<Transferencia> transferencias = cuenta1.getTransferenciasEnviadas();
            for (Transferencia t : transferencias) {
                System.out.println(t);
            }

            List<Transferencia> transferenciasRecibidas = cuenta2.getTransferenciasRecibidas();
            for (Transferencia t : transferenciasRecibidas) {
                System.out.println(t);
            }

            System.out.println("Transferencia realizada exitosamente.");
            List<Cuenta> cuentas = List.of(cuenta1, cuenta2);
            for (Cuenta c : cuentas) {
                System.out.println(c);
            }
            System.out.println("Cuentas y transferencia creadas exitosamente.");
            return 0;
        }
    }
}