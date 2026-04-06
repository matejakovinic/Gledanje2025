public abstract class Video {

    private int trajanjeMinuti;

    public Video(int trajanjeMinuti) {
        this.trajanjeMinuti = trajanjeMinuti;
    }

    public abstract int preostaloZaGledanjeOd(int a);
    public abstract boolean mozeDaGleda(Korisnik korisnik);

    public int getTrajanjeMinuti() {return trajanjeMinuti;}
    public void setTrajanjeMinuti(int trajanjeMinuti) {this.trajanjeMinuti = trajanjeMinuti;}
}
