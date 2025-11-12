public class DespesaComplexa implements TipoDespesa{
    private static DespesaComplexa despesaComplexa = new DespesaComplexa();

    private DespesaComplexa() {};

    public static DespesaComplexa getTipoDespesaComplexa() {
        return despesaComplexa;
    }
}
