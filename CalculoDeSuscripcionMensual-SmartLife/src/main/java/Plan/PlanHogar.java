package Plan;

import Cliente.Cliente;

public class PlanHogar implements Plan {
    private final double tarifaBase;

    public PlanHogar(double tarifaBase) {
        this.tarifaBase = tarifaBase;
    }

    public double tarifa(Cliente cliente) {
        return this.tarifaBase;
    }
}
