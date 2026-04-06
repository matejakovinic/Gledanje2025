import java.util.ArrayList;
import java.util.List;

public class Serija implements Recenzibilno  {

    private String naslov;
    private String autor;
    private int ogranicenjeGodina;
    private Zanr zanr;
    private List<EpizodaSerije> epizode = new ArrayList<>();
    private List<Recenzija> recenzije = new ArrayList<>();

    public Serija(Zanr zanr,String naslov, String autor) {
        this.naslov = naslov;
        this.autor = autor;
        this.zanr = zanr;
    }

    public boolean dodajEpizodu(int redniBroj, String sinopsis) {
        // 1. Provera da li već postoji epizoda sa tim brojem
        for (EpizodaSerije e : epizode) {
            if (e.getRedniBroj() == redniBroj) {
                return false;
            }
        }
        // 2. Kreiranje nove epizode
        EpizodaSerije nova = new EpizodaSerije(0,redniBroj, sinopsis, this);
        // 3. Dodavanje u listu
        epizode.add(nova);
        return true;
    }
    public List<EpizodaSerije> vratiEpizodeRedom() {
        List<EpizodaSerije> kopija = new ArrayList<>(epizode);

        kopija.sort((e1, e2) -> Integer.compare(e1.getRedniBroj(), e2.getRedniBroj()));

        return kopija;
    }

        @Override
        public boolean dodajRecenziju(Korisnik k, String tekst, int ocena) {

            if (ocena < 1 || ocena > 5) return false;
            // proveri da li je odgledao SVE epizode
            for (EpizodaSerije e : epizode) {

                boolean odgledaoEpizodu = false;
                for (Gledanje g : k.getGledanja()) {
                    if (g.getVideo().equals(e) && g.isJeZavrseno()) {
                        odgledaoEpizodu = true;
                        break;
                    }
                }
                if (!odgledaoEpizodu) {
                    return false; // čim jedna nije → nema recenzije
                }
            }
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

    public String getAutor() {return autor;}
    public void setAutor(String autor) {this.autor = autor;}

    public int getOgranicenjeGodina() {return ogranicenjeGodina;}
    public void setOgranicenjeGodina(int ogranicenjeGodina) {this.ogranicenjeGodina = ogranicenjeGodina;}

    public Zanr getZanr() {return zanr;}
    public void setZanr(Zanr zanr) {this.zanr = zanr;}

    public List<EpizodaSerije> getEpizode() {return epizode;}
    public void setEpizode(List<EpizodaSerije> epizode) {this.epizode = epizode;}
}
