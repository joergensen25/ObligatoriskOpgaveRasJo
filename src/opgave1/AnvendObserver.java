package opgave1;

public class AnvendObserver {
    public static void main(String[] args) {

        Saelger hansen = new Saelger("Hansen");
        Indkoeber jensen = new Indkoeber("Jensen");

        BogTitel bogAA = new BogTitel("Anders And", 6);
        BogTitel bogJava = new BogTitel("Java", 8);

        Kunde k1 = new Kunde("Læsehest1");
        Kunde k2 = new Kunde("Læsehest2");
        Kunde k3 = new Kunde("Læsehest3");

        bogAA.addObserver(hansen);

        bogAA.addObserver(jensen);
        bogJava.addObserver(jensen);


        bogJava.etKoeb(k1);
        bogJava.etKoeb(k2);
        bogJava.etKoeb(k3);

        bogAA.etKoeb(k1);
        bogAA.etKoeb(k2);
        bogAA.etKoeb(k3);




    }
}
