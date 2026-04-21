package opgave2;

public class Trekant extends Figur {

    private double grundlinje;
    private double hoejde;

    public Trekant(String navn, double grundlinje, double hoejde) {
        super(navn);
        this.grundlinje = grundlinje;
        this.hoejde = hoejde;
    }


    @Override
    public double getAreal() {
        return (hoejde * grundlinje) / 2.0;
    }
}
