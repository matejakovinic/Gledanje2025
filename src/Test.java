import java.util.*;
public class Test {

    public static void main(String[] args) {

        // 🔹 FILMOVI
        Film f1 = new Film(120, "Inception", "Nolan", Zanr.AKCIJA, 13);
        Film f2 = new Film(90, "Titanic", "Cameron", Zanr.DRAMA, 12);
        Film f3 = new Film(110, "Joker", "Phillips", Zanr.TRILER, 16);
        // 🔹 SERIJE
        Serija s1 = new Serija(Zanr.DRAMA, "Breaking Bad", "Gilligan");
        Serija s2 = new Serija(Zanr.TRILER, "Dark", "Baran");
        // 🔹 EPIZODE
        s1.dodajEpizodu(1, "Pilot");
        s1.dodajEpizodu(2, "Druga");
        s1.dodajEpizodu(3, "Treca");

        s2.dodajEpizodu(1, "Ep1");
        s2.dodajEpizodu(2, "Ep2");
        s2.dodajEpizodu(3, "Ep3");
        // 🔹 KORISNICI
        Korisnik k1 = new Korisnik("mateja", 20);
        Korisnik k2 = new Korisnik("pera", 15);
        // 🔹 GLEDANJE
        k1.zapocniGledanje(f1); // film
        EpizodaSerije ep = s1.vratiEpizodeRedom().get(0);
        k1.zapocniGledanje(ep); // epizoda
        // 🔹 SIMULACIJA GLEDANJA
        for (Gledanje g : k1.getGledanja()) {
            g.gledaj(200); // završi gledanje
        }
        // 🔹 TEST PREOSTALO
        for (Gledanje g : k1.getGledanja()) {
            System.out.println("Preostalo: " + g.preostaloZaGledanje());
        }
        // 🔹 TEST MOZE DA GLEDA
        System.out.println("k2 moze film: " + f1.mozeDaGleda(k2));
        // 🔹 RECENZIJE
        f1.dodajRecenziju(k1, "Top film", 5);
        // mora sve epizode za seriju
        for (EpizodaSerije e : s1.vratiEpizodeRedom()) {
            k1.zapocniGledanje(e);
            for (Gledanje g : k1.getGledanja()) {
                if (g.getVideo().equals(e)) {
                    g.gledaj(1000);
                }
            }
        }
        s1.dodajRecenziju(k1, "Odlicna serija", 5);
        // 🔹 NAJBOLJI
        List<Film> filmovi = new ArrayList<>();
        filmovi.add(f1);
        filmovi.add(f2);
        filmovi.add(f3);
        Najbolji n = new Najbolji();
        List<Film> najbolji = n.najboljiFilmoviPoZanru(filmovi);
        System.out.println("Najbolji filmovi:");
        for (Film f : najbolji) {
            System.out.println(f.getNaslov() + " " + f.prosecnaOcena());
        }
    }
}
