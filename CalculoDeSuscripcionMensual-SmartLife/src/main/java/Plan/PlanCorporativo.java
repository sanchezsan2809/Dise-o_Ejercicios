package Plan;


import Cliente.Cliente;
import lombok.Setter;

public class PlanCorporativo implements Plan {
    private @Setter double tarifaBase;

    public PlanCorporativo(double tarifaBase) {
        this.tarifaBase = tarifaBase;
    }

    public double tarifa(Cliente cliente) {
        return this.tarifaBase * (1 - cliente.descuentoPorcentual() / 100);
    }
}
