public class Motorista {
    private boolean cnhAtiva;
    private int anosEmpresa;

    public Motorista(boolean cnhAtiva, int anosEmpresa) {
        this.cnhAtiva = cnhAtiva;
        this.anosEmpresa = anosEmpresa;
    }

    public boolean isCnhAtiva() { return cnhAtiva; }
    public int getAnosEmpresa() { return anosEmpresa; }
}