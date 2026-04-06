public class Recenzija {

    private Korisnik korisnik;
    private String tekst;
    private int ocena;

    public Recenzija(Korisnik korisnik, String tekst, int ocena) {
        this.korisnik = korisnik;
        this.tekst = tekst;
        this.ocena = ocena;
    }


    public Korisnik getKorisnik() {return korisnik;}
    public void setKorisnik(Korisnik korisnik) {this.korisnik = korisnik;}

    public String getTekst() {return tekst;}
    public void setTekst(String tekst) {this.tekst = tekst;}

    public int getOcena() {return ocena;}
    public void setOcena(int ocena) {this.ocena = ocena;}
}
