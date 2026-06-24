package com.uce.edu.ec.taller.application.service;
import com.uce.edu.ec.taller.domain.model.Cuenta;
import com.uce.edu.ec.taller.domain.model.Transferencia;
import com.uce.edu.ec.taller.domain.repository.CuentaRepository;
import com.uce.edu.ec.taller.domain.repository.TransferenciaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class TransferenciaService {

    @Inject
    private CuentaRepository cuentaRepository;

    @Inject
    private TransferenciaRepository transferenciaRepository;

    public void realizarTransferencia(Transferencia transferencia) {

        Cuenta origen = cuentaRepository.obtenerCuentaPorNumero(
                transferencia.getCuentaOrigen().getNumeroCuenta());

        Cuenta destino = cuentaRepository.obtenerCuentaPorNumero(
                transferencia.getCuentaDestino().getNumeroCuenta());

        if (origen == null) {
            throw new RuntimeException("La cuenta origen no existe.");
        }

        if (destino == null) {
            throw new RuntimeException("La cuenta destino no existe.");
        }

        if (origen.getSaldo().compareTo(transferencia.getMonto()) < 0) {
            throw new RuntimeException("Saldo insuficiente.");
        }

        origen.setSaldo(
                origen.getSaldo().subtract(transferencia.getMonto()));

        destino.setSaldo(
                destino.getSaldo().add(transferencia.getMonto()));

        cuentaRepository.actualizarCuenta(origen);
        cuentaRepository.actualizarCuenta(destino);

        transferenciaRepository.insertarTransferencia(transferencia);

        System.out.println("--------------------------------");
        System.out.println("Débito realizado");
        System.out.println("Cuenta origen: " + origen.getNumeroCuenta());
        System.out.println("Saldo actual: " + origen.getSaldo());

        System.out.println("--------------------------------");
        System.out.println("Transferencia realizada");
        System.out.println("Monto: $" + transferencia.getMonto());

        System.out.println("--------------------------------");
        System.out.println("Transacción recibida");
        System.out.println("Cuenta destino: " + destino.getNumeroCuenta());
        System.out.println("Nuevo saldo: " + destino.getSaldo());
    }
}
