import java.util.ArrayList;

public abstract class Funcionario {
    protected ArrayList listaDespesas = new ArrayList();
    private Funcionario funcionarioSuperior;

    public Funcionario getFuncionarioSuperior() {
        return funcionarioSuperior;
    }

    public void setFuncionarioSuperior(Funcionario funcionarioSuperior) {
        this.funcionarioSuperior = funcionarioSuperior;
    }

    public abstract String getDescricaoCargoFuncionario();

    public String aprovarDespesa(Despesa despesa) {
        if (listaDespesas.contains(despesa.getTipoDespesa())) {
            return getDescricaoCargoFuncionario();
        } else {
            if (funcionarioSuperior != null) {
                return funcionarioSuperior.aprovarDespesa(despesa);
            } else {
                return "Despesa sem aprovação";
            }
        }
    }
}