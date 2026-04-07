package FacturaMensual;

import Cliente.Cliente;

public class FacturaMensual {
    private final Cliente cliente;

    public FacturaMensual(Cliente cliente) {
        this.cliente = cliente;
    }

    public double calcularMonto() {
        return cliente.plan.tarifa(cliente);
    }
}
