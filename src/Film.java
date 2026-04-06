import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Film extends Video implements Recenzibilno{

    private String naslov;
    private String reziser;
    private int ogranicenjeGodina;
    private Zanr zanr;
    private List<Recenzija> recenzije = new ArrayList<>();


    public Film(int trajanjeMinuti, String naslov, String reziser, Zanr zanr,int ogranicenjeGodina) {
        super(trajanjeMinuti);
        this.naslov = naslov;
        this.reziser = reziser;
        this.ogranicenjeGodina = ogranicenjeGodina;
        this.zanr = zanr;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Film film = (Film) o;
        return Objects.equals(naslov, film.naslov);
    }

    @Override
    public int preostaloZaGledanjeOd(int odgledano) {
        return getTrajanjeMinuti() - odgledano;
    }
    @Override
    public boolean mozeDaGleda(Korisnik k) {
        if(k.getBrojGodina() < ogranicenjeGodina) return false;
        if(k.vratiZapoceta().contains(this)) return false;
        return true;
    }
        @Override
        public boolean dodajRecenziju(Korisnik k, String tekst, int ocena) {

            // 1. validacija ocene
            if (ocena < 1 || ocena > 5) return false;
            // 2. mora da je ODGLDAO DO KRAJA
            boolean odgledao = false;
            for (Gledanje g : k.getGledanja()) {
                if (g.getVideo().equals(this) && g.isJeZavrseno()) {
                    odgledao = true;
                    break;
                }
            }
            if (!odgledao) return false;
            // 3. dodavanje recenzije
            recenzije.add(new Recenzija(k, tekst, ocena));
            return true;
        }

    public double prosecnaOcena() {
        if (recenzije.isEmpty()) return 0;

        int suma = 0;
        for (Recenzija r : recenzije) {
            suma += r.getOcena();
        }
        return (double) suma / recenzije.size();
    }


    public String getNaslov() {return naslov;}
    public void setNaslov(String naslov) {this.naslov = naslov;}

    public String getReziser() {return reziser;}
    public void setReziser(String reziser) {this.reziser = reziser;}

    public int getOgranicenjeGodina() {return ogranicenjeGodina;}
    public void setOgranicenjeGodina(int ogranicenjeGodina) {this.ogranicenjeGodina = ogranicenjeGodina;}

    public Zanr getZanr() {return zanr;}
    public void setZanr(Zanr zanr) {this.zanr = zanr;}
}
