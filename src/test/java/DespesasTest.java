import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DespesasTest {
    FuncionarioGerente gerente;
    FuncionarioDiretor diretor;
    FuncionarioSupervisor supervisor;

    @BeforeEach
    void setUp() {
        gerente = new FuncionarioGerente(null);
        diretor = new FuncionarioDiretor(gerente);
        supervisor = new FuncionarioSupervisor(diretor);
    }


    @Test
    void deveRetornarSupervisorParaAprovacaoDespesa() {
        assertEquals("Supervisor", supervisor.aprovarDespesa(new Despesa(DespesaSimples.getTipoDespesaSimples())));
    }

    @Test
    void deveRetornarDiretorParaAprovacaoDespesa() {
        assertEquals("Diretor", supervisor.aprovarDespesa(new Despesa(DespesaMediana.getTipoDespesaMediana())));
    }

    @Test
    void deveRetornarGerenteParaAprovacaoDespesa() {
        assertEquals("Gerente", supervisor.aprovarDespesa(new Despesa(DespesaComplexa.getTipoDespesaComplexa())));
    }
}
