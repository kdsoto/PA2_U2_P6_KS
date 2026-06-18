package com.uce.edu.ec;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.uce.edu.ec.application.service.CiudadanoService;
import com.uce.edu.ec.application.service.ClienteService;
import com.uce.edu.ec.application.service.CredencialService;
import com.uce.edu.ec.application.service.ProfesorService;
import com.uce.edu.ec.domain.model.Ciudadano;
import com.uce.edu.ec.domain.model.Cliente;
import com.uce.edu.ec.domain.model.Credencial;
import com.uce.edu.ec.domain.model.Pedido;
import com.uce.edu.ec.domain.model.Profesor;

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
        private CiudadanoService ciudadanoService;

        @Inject
        private ProfesorService profesorService;

        @Inject
        private CredencialService credencialService;

        @Inject
        private ClienteService clienteService;

        @Override
        public int run(String... args) throws Exception {

            Cliente cliente = new Cliente();
            cliente.setCedula("1234567890");
            cliente.setNombre("Juan Perez");

            Pedido p1 = new Pedido();
            p1.setTotal(Double.valueOf(10));
            p1.setCliente(cliente);
            p1.setFecha(LocalDate.of(2026, 1, 1));

            Pedido p2 = new Pedido();
            p2.setTotal(Double.valueOf(20));
            p2.setCliente(cliente);
            p2.setFecha(LocalDate.of(2026, 1, 2));

            Pedido p3 = new Pedido();
            p3.setTotal(Double.valueOf(30));
            p3.setCliente(cliente);
            p3.setFecha(LocalDate.of(2026, 1, 3));

            List<Pedido> pd1 = new ArrayList<>();
            pd1.add(p1);
            pd1.add(p2);
            pd1.add(p3);

            cliente.setPedidos(pd1);

            Cliente cliente2 = new Cliente();
            cliente2.setCedula("0987654321");
            cliente2.setNombre("Maria Gomez");

            Pedido p4 = new Pedido();
            p4.setTotal(Double.valueOf(40));
            p4.setCliente(cliente2);
            p4.setFecha(LocalDate.of(2026, 1, 4));

            Pedido p5 = new Pedido();
            p5.setTotal(Double.valueOf(50));
            p5.setCliente(cliente2);
            p5.setFecha(LocalDate.of(2026, 1, 5));
            
            List<Pedido> pd2 = new ArrayList<>();
            pd2.add(p4);
            pd2.add(p5);

            cliente2.setPedidos(pd2);

            this.clienteService.crearCliente(cliente);
            this.clienteService.crearCliente(cliente2);

            return 0;
        }

    }

}
