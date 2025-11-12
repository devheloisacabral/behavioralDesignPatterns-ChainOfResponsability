public class DespesaSimples implements TipoDespesa{

    private static DespesaSimples despesaSimples = new DespesaSimples();

    private DespesaSimples() {};

    public static DespesaSimples getTipoDespesaSimples() {
        return despesaSimples;
    }
}
