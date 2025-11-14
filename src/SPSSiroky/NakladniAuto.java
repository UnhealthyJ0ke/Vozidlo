package SPSSiroky;

public class NakladniAuto extends Osobak {
    private int nakladniProstor;

    public NakladniAuto() {
    }

    public int getNakladniProstor() {
        return nakladniProstor;
    }

    public void setNakladniProstor(int nakladniProstor) {
        this.nakladniProstor = nakladniProstor;
    }

    @Override
    public void telemetrie() {
        super.telemetrie();
        System.out.println(nakladniProstor);
    }
}
