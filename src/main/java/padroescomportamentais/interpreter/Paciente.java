package padroescomportamentais.interpreter;

public class Paciente {
    private double diasInternacao;
    private double valorDiaria;
    private double taxaAdministrativa;

    public double getDiasInternacao() {
        return diasInternacao;
    }

    public void setDiasInternacao(double diasInternacao) {
        this.diasInternacao = diasInternacao;
    }

    public double getValorDiaria() {
        return valorDiaria;
    }

    public void setValorDiaria(double valorDiaria) {
        this.valorDiaria = valorDiaria;
    }

    public double getTaxaAdministrativa() {
        return taxaAdministrativa;
    }

    public void setTaxaAdministrativa(double taxaAdministrativa) {
        this.taxaAdministrativa = taxaAdministrativa;
    }

    public double calcularCustoInternacao() {
        return Hospital.calcularCustoInternacao(
                this.diasInternacao,
                this.valorDiaria,
                this.taxaAdministrativa
        );
    }
}
