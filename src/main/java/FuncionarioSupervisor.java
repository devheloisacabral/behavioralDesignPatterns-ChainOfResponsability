public class FuncionarioSupervisor extends Funcionario{

    public FuncionarioSupervisor(Funcionario superiorDireto) {
        listaDespesas.add(DespesaSimples.getTipoDespesaSimples());
        setFuncionarioSuperior(superiorDireto);
    }

    public String getDescricaoCargoFuncionario() {
        return "Supervisor";
    }
}
