public class Gledanje {

    private int poslednjiMinut;
    private boolean jeZavrseno;
    private Video video;
    private Korisnik korisnik;

    public Gledanje(Korisnik korisnik, Video video) {
        this.korisnik = korisnik;
        this.video = video;
        this.poslednjiMinut = 0; //bitno
        this.jeZavrseno = false;

    }

    public void gledaj(int minuti) {

        if (jeZavrseno) return;
        poslednjiMinut += minuti;
        if (poslednjiMinut >= video.getTrajanjeMinuti()) {
            poslednjiMinut = video.getTrajanjeMinuti();
            jeZavrseno = true;
        }
    }
    public int preostaloZaGledanje(){
        return video.getTrajanjeMinuti() - poslednjiMinut;
    }

    public int getPoslednjiMinut() {return poslednjiMinut;}
    public void setPoslednjiMinut(int poslednjiMinut) {this.poslednjiMinut = poslednjiMinut;}

    public boolean isJeZavrseno() {return jeZavrseno;}
    public void setJeZavrseno(boolean jeZavrseno) {this.jeZavrseno = jeZavrseno;}

    public Video getVideo() {return video;}
    public void setVideo(Video video) {this.video = video;}

    public Korisnik getKorisnik() {return korisnik;}
    public void setKorisnik(Korisnik korisnik) {this.korisnik = korisnik;}
}
