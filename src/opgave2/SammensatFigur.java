package opgave2;

import java.util.ArrayList;
import java.util.List;

public class SammensatFigur extends Figur {

    private List<Figur> figurer = new ArrayList<>();

    public SammensatFigur(String navn) {
        super(navn);
    }

    public void addFigur(Figur figur) {
        figurer.add(figur);
    }

    public void removeFigur(Figur figur) {
        figurer.remove(figur);
    }

    public void tegn() {
        for (Figur figur : figurer) {
            figur.tegn();
        }
    }

    @Override
    public double getAreal() {
        double samletAreal = 0;
        for (Figur figur : figurer) {
            samletAreal += figur.getAreal();
        }
        return samletAreal;
    }
}
