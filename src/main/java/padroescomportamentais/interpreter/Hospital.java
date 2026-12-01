package padroescomportamentais.interpreter;

public class Hospital {

    public static String formula = "diasInternacao * valorDiaria + taxaAdministrativa";

    public static double calcularCustoInternacao(
            double diasInternacao,
            double valorDiaria,
            double taxaAdministrativa
    ) {
        String expressao;
        expressao = formula.replace("diasInternacao", Double.toString(diasInternacao));
        expressao = expressao.replace("valorDiaria", Double.toString(valorDiaria));
        expressao = expressao.replace("taxaAdministrativa", Double.toString(taxaAdministrativa));
        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas(expressao);
        return interpretador.interpretar();
    }
}
