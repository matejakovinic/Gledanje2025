import java.util.ArrayList;
import java.util.List;

public class Korisnik {

    private String korisnickoIme;
    private int brojGodina;
    private List<Gledanje> gledanja = new ArrayList<>();


    public Korisnik(String korisnickoIme, int brojGodina) {
        this.korisnickoIme = korisnickoIme;
        this.brojGodina = brojGodina;
    }

    public boolean zapocniGledanje(Video v) {

        if (!v.mozeDaGleda(this)) return false;

        Gledanje g = new Gledanje(this, v);
        gledanja.add(g);
        return true;
    }

    public List<Video> vratiZapoceta() {

        List<Video> rezultat = new ArrayList<>();

        for (Gledanje g : gledanja) {
            if (!g.isJeZavrseno()) {
                rezultat.add(g.getVideo());
            }
        }
        return rezultat;
    }

    public String getKorisnickoIme() {return korisnickoIme;}
    public void setKorisnickoIme(String korisnickoIme) {this.korisnickoIme = korisnickoIme;}

    public int getBrojGodina() {return brojGodina;}
    public void setBrojGodina(int brojGodina) {this.brojGodina = brojGodina;}

    public List<Gledanje> getGledanja() {return gledanja;}
    public void setGledanja(List<Gledanje> gledanja) {this.gledanja = gledanja;}
}
