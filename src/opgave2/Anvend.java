package opgave2;

public class Anvend {
    public static void main(String[] args) {
        Figur rektangel1 = new Rektangel("Rektangel 1", 3, 4);
        Figur trekant1 = new Trekant("Trekant 1", 6, 8);
        Figur ellipse1 = new Ellipse("Ellipse 1", 8, 5.5);
        Figur rektangel2 = new Rektangel("Rektangel 2", 6, 4.5);
        Figur trekant2 = new Trekant("Trekant 2", 5.4, 6.4);
        Figur ellipse2 = new Ellipse("Ellipse 2", 6.8, 6.2);

        SammensatFigur sammensat1 = new SammensatFigur("Sammensat figur 1");
        sammensat1.addFigur(rektangel1);
        sammensat1.addFigur(trekant1);
        sammensat1.addFigur(ellipse1);

        SammensatFigur sammensat2 = new SammensatFigur("Sammensat figur 2");
        sammensat2.addFigur(rektangel2);
        sammensat2.addFigur(trekant2);

        SammensatFigur endeligFigur = new SammensatFigur("Den endelige tegning");
        endeligFigur.addFigur(sammensat1);
        endeligFigur.addFigur(sammensat2);
        endeligFigur.addFigur(ellipse2);

        endeligFigur.tegn();

        System.out.println("Det samlede areal for tegningen er " + endeligFigur.getAreal());

    }
}
