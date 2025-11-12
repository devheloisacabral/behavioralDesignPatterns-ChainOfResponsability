public class FuncionarioGerente extends Funcionario{

    public FuncionarioGerente(Funcionario superiorDireto) {
        listaDespesas.add(DespesaComplexa.getTipoDespesaComplexa());
        setFuncionarioSuperior(superiorDireto);
    }

    public String getDescricaoCargoFuncionario() {
        return "Gerente";
    }
}
