package Plan;

import Cliente.Cliente;
import lombok.Setter;


public class PlanComercio implements Plan {
    private @Setter double tarifaBase;
    private @Setter double adicionalPorDispositivo;

    public PlanComercio(double tarifaBase, double adicionalPorDispositivo) {
        this.tarifaBase = tarifaBase;
        this.adicionalPorDispositivo = adicionalPorDispositivo;
    }

    public double tarifa(Cliente cliente) {
        return this.tarifaBase + this.adicionalPorDispositivo * cliente.cantDispositivos();
    }
}
