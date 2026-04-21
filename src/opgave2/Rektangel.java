package opgave2;

public class Rektangel extends Figur {

    private double laengde;
    private double bredde;

    public Rektangel(String navn, double laengde, double bredde) {
        super(navn);
        this.laengde = laengde;
        this.bredde = bredde;
    }

    @Override
    public double getAreal() {
        return laengde * bredde;
    }
}
