package Cliente;

import Plan.Plan;

public class Cliente {
    private final int cantDispositivos;
    private final double descuentoPorcentual;
    public Plan plan;

    public Cliente(int cantDispositivos, double descuentoPorcentual, Plan plan) {
        this.cantDispositivos = cantDispositivos;
        this.descuentoPorcentual = descuentoPorcentual;
        this.plan = plan;
    }

    public double cantDispositivos() {
        return this.cantDispositivos;
    }

    public double descuentoPorcentual() {
        return this.descuentoPorcentual;
    }
}
