package FacturaMensual;

import Cliente.Cliente;
import Plan.PlanHogar;
import Plan.PlanCorporativo;
import Plan.PlanComercio;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;

class FacturaMensualTest {

    private static final double TARIFA_BASE_HOGAR = 2500;

    @Test
    @DisplayName("La factura de un cliente con un Plan Hogar es la tarifa base")

    public void clienteConPlanHogar() {
        PlanHogar planHogar = new PlanHogar(TARIFA_BASE_HOGAR);
        Cliente clienteFamiliar = new Cliente(0, 0, planHogar);

        FacturaMensual facturaClienteFamiliar = new FacturaMensual(clienteFamiliar);

        Assertions.assertEquals(TARIFA_BASE_HOGAR, facturaClienteFamiliar.calcularMonto());
    }

    private static final double TARIFA_BASE_COMERCIO = 2500;
    private static final int CANT_DISPOSITIVOS = 6;
    private static final double ADICIONAL_POR_DISPOSITIVO = 100;

    @Test
    @DisplayName("La factura de un cliente con un Plan Comercio es la " +
            "tarifa base mas el adicional por dispositivo multiplicado por ")
    public void clienteConPlanComercio() {
        PlanComercio planComercio = new PlanComercio(TARIFA_BASE_COMERCIO, ADICIONAL_POR_DISPOSITIVO);
        Cliente clienteComercio = new Cliente(CANT_DISPOSITIVOS, 0, planComercio);

        FacturaMensual facturaClienteComercio = new FacturaMensual(clienteComercio);

        Assertions.assertEquals(TARIFA_BASE_COMERCIO + ADICIONAL_POR_DISPOSITIVO * CANT_DISPOSITIVOS, facturaClienteComercio.calcularMonto());
    }

    private static final double TARIFA_BASE_CORPORATIVO = 3000;
    private static final double DESCUENTO_PORCENTUAL = 15;

    @Test
    @DisplayName("La factura de un cliente con un Plan Corporativo es la " +
            "tarifa base menos el descuento del cliente")
    public void clienteConPlanCorporativo() {

        PlanCorporativo planCorporativo = new PlanCorporativo(TARIFA_BASE_CORPORATIVO);
        Cliente clienteCorporativo = new Cliente(0, DESCUENTO_PORCENTUAL, planCorporativo);

        FacturaMensual facturaClienteCorporativo = new FacturaMensual(clienteCorporativo);

        Assertions.assertEquals(TARIFA_BASE_CORPORATIVO * (1 - DESCUENTO_PORCENTUAL / 100), facturaClienteCorporativo.calcularMonto());
    }
}