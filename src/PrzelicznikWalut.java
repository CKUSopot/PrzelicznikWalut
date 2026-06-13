import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Zadanie 1 – FlowLayout: Przelicznik walut
 * Napisz aplikację PrzelicznikWalut z FlowLayout, która zawiera: etykietę „Kwota w PLN:", pole
 * tekstowe, przycisk „Przelicz na EUR" i etykietę wyniku. Po kliknięciu przycisku program przelicza
 * kwotę na euro (kurs 1 EUR = 4.32 PLN) i wyświetla wynik na etykiecie. Obsłuż błąd, gdy użytkownik
 * wpisze nieprawidłową wartość.
 */

public class PrzelicznikWalut extends JFrame {
    private JLabel lblKwota;
    private JTextField txtKwota;
    private JButton btnAdd;
    private JLabel lblWynik;

    public  PrzelicznikWalut() {
        setTitle("Przelicznik Walut");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400,100);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout(FlowLayout.CENTER));
        JLabel lblKwota = new JLabel("Kwota w PLN");
        JTextField txtKwota = new JTextField(5);
        JButton btnAdd = new JButton("Przelicz na EUR");
        JLabel lblWynik = new JLabel("Wynik w EUR");

        add(lblKwota);
        add(txtKwota);
        add(btnAdd);
        add(lblWynik);

        btnAdd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double kwota = Double.parseDouble(txtKwota.getText());
                    double wynikEuro = kwota / 4.32;
                    lblWynik.setText(String.format("Wynik w EUR: %.2f", wynikEuro));
                }catch (NumberFormatException ex){
                    lblWynik.setText("Błąd!");
                };
            }
        });

    }


    public static void main(String[] args) {
        new PrzelicznikWalut().setVisible(true);
    }
}
