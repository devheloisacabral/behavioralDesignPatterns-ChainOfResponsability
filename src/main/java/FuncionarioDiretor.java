public class FuncionarioDiretor extends Funcionario {

    public FuncionarioDiretor(Funcionario superiorDireto) {
        listaDespesas.add(DespesaMediana.getTipoDespesaMediana());
        setFuncionarioSuperior(superiorDireto);
    }

    public String getDescricaoCargoFuncionario() {
        return "Diretor";
    }
}
