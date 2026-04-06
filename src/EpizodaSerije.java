public class EpizodaSerije extends Video{

    private int redniBroj;
    private String sinopsis;
    private Serija serija;

    public EpizodaSerije(int trajanjeMinuti, int redniBroj, String sinopsis, Serija serija) {
        super(trajanjeMinuti);
        this.redniBroj = redniBroj;
        this.sinopsis = sinopsis;
        this.serija = serija;
    }

    public EpizodaSerije vratiSledecu() {
        for (EpizodaSerije e : serija.vratiEpizodeRedom()) {
            if (e.getRedniBroj() == this.redniBroj + 1) {
                return e;
            }
        }
        return null;
    }
    @Override
    public int preostaloZaGledanjeOd(int odgledano) {
        int preostalo = 0;
        for (EpizodaSerije e : serija.vratiEpizodeRedom()) {
            int trajanje = e.getTrajanjeMinuti();
            if (odgledano >= trajanje) {
                // cela epizoda odgledana
                odgledano -= trajanje;
            } else {
                // ova epizoda je delimično ili uopšte nije gledana
                preostalo += (trajanje - odgledano);
                odgledano = 0;
            }
        }
        return preostalo;
    }

    @Override
    public boolean mozeDaGleda(Korisnik k) {
        if (k.getBrojGodina() < serija.getOgranicenjeGodina()) return false;
        if (k.vratiZapoceta().contains(this)) return false;
        return true;
    }

    public int getRedniBroj() {return redniBroj;}
    public void setRedniBroj(int redniBroj) {this.redniBroj = redniBroj;}

    public String getSinopsis() {return sinopsis;}
    public void setSinopsis(String sinopsis) {this.sinopsis = sinopsis;}

    public Serija getSerija() {return serija;}
    public void setSerija(Serija serija) {this.serija = serija;}
}
