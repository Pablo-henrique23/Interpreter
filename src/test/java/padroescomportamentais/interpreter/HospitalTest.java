package padroescomportamentais.interpreter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HospitalTest {

    @Test
    void deveCalcularCustoDeInternacao() {
        assertEquals(
                550.0,
                Hospital.calcularCustoInternacao(3.0, 150.0, 100.0),
                0.0001
        );
    }

    @Test
    void deveCalcularCustoComValoresDecimais() {
        assertEquals(
                381.25,
                Hospital.calcularCustoInternacao(2.5, 120.5, 80.0),
                0.0001
        );
    }

    @Test
    void deveCalcularCustoDePaciente() {
        Paciente paciente = new Paciente();
        paciente.setDiasInternacao(4.0);
        paciente.setValorDiaria(200.0);
        paciente.setTaxaAdministrativa(75.0);

        assertEquals(875.0, paciente.calcularCustoInternacao(), 0.0001);
    }

    @Test
    void deveCalcularApenasTaxaQuandoNaoHaDiarias() {
        assertEquals(
                50.0,
                Hospital.calcularCustoInternacao(0.0, 180.0, 50.0),
                0.0001
        );
    }
}
