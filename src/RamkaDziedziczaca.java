import javax.swing.*;
import java.awt.*;

class MojaRamka extends JFrame {
    JLabel etykietka; //deklaracja etykietki
    public MojaRamka(){
        setTitle("Ramka dziedzicząca po JFrame");
        setSize(500,250);
        setLocation(500,500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true);
        //definicja etykietki z ustawionym napisem na środku
        etykietka = new JLabel("etykietka dodana do okienka", SwingConstants.CENTER);
        //dodanie zdefiniowanej powyzej etykietki do okienka
        add(etykietka, BorderLayout.CENTER);
    }

    /**
     * Metoda pozwalająca na zmianę napisu na etykiecie
     * dodanej do programu
     * @param tekstEtykietki - nowy napis etykiety
     */
    public void ustawTekstEtykietki(String tekstEtykietki){
        etykietka.setText(tekstEtykietki);
    }

    /**
     * Metoda pozwalająca na zmianę położenia okna
     * @param x - pozycja x okna
     * @param y - pozycja y okna
     */
    public void ustawPolozenie(int x, int y){
        setLocation(x, y);
    }
}




public class RamkaDziedziczaca {
    public static void main(String[] args){
        //definicja nowego okna
        MojaRamka mojaRamka1 = new MojaRamka();
        //uwidocznienie okna
        mojaRamka1.setVisible(true);
        //zmiana napisu etykiety
        mojaRamka1.ustawTekstEtykietki("To jest zmieniony napis");
        //zmiana położenia etykiety
        mojaRamka1.ustawPolozenie(200,200);


        MojaRamka mojaRamka2 = new MojaRamka();
        mojaRamka2.setVisible(true);
        mojaRamka2.ustawTekstEtykietki("To jest ramka druga");
        mojaRamka2.ustawPolozenie(500, 200);
    }
}