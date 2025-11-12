public class DespesaMediana implements TipoDespesa{
    private static DespesaMediana despesaMediana = new DespesaMediana();

    private DespesaMediana() {};

    public static DespesaMediana getTipoDespesaMediana() {
        return despesaMediana;
    }
}
