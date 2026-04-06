import java.util.ArrayList;
import java.util.List;

public class Najbolji {

    public List<Film> najboljiFilmoviPoZanru(List<Film> filmovi) {

        List<Film> rezultat = new ArrayList<>();
        List<Zanr> zanrovi = new ArrayList<>();

        // skupljanje žanrova
        for (Film f : filmovi) {
            if (!zanrovi.contains(f.getZanr())) {
                zanrovi.add(f.getZanr());
            }
        }
        // za svaki žanr traži najbolji
        for (Zanr zanr : zanrovi) {

            Film najbolji = null;
            for (Film f : filmovi) {

                if (f.getZanr().equals(zanr)) {
                    if (najbolji == null ||
                            f.prosecnaOcena() > najbolji.prosecnaOcena()) {
                        najbolji = f;
                    }
                }
            }
            if (najbolji != null) {
                rezultat.add(najbolji);
            }
        }
        return rezultat;
    }

    public List<Serija> najboljeSerijePoZanru(List<Serija> serije) {

        List<Serija> rezultat = new ArrayList<>();
        List<String> zanrovi = new ArrayList<>();

        for (Serija s : serije) {
            if (!zanrovi.contains(s.getZanr())) {
                zanrovi.add(s.getZanr().toString());
            }
        }

        for (String zanr : zanrovi) {

            Serija najbolja = null;
            for (Serija s : serije) {
                if (s.getZanr().equals(zanr)) {
                    if (najbolja == null ||
                            s.prosecnaOcena() > najbolja.prosecnaOcena()) {
                        najbolja = s;
                    }
                }
            }
            if (najbolja != null) {
                rezultat.add(najbolja);
            }
        }
        return rezultat;
    }
}
