import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Main extends JFrame {

    public Main() {

        setTitle("Formularz Weryfikacji");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());


        JLabel labelWiek = new JLabel("Podaj wiek:");
        JTextField poleWieku = new JTextField(10);
        JCheckBox checkboxRegulamin = new JCheckBox("Akceptuję regulamin");
        JButton przyciskZatwierdz = new JButton("Potwierdz");


        add(labelWiek);
        add(poleWieku);
        add(checkboxRegulamin);
        add(przyciskZatwierdz);


        przyciskZatwierdz.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int wiek = Integer.parseInt(poleWieku.getText());
                    boolean zaakceptowano = checkboxRegulamin.isSelected();

                    if (wiek >= 18 && zaakceptowano) {
                        JOptionPane.showMessageDialog(null, "Rejestracja pomyślna!");
                    } else {
                        JOptionPane.showMessageDialog(null, "Wymagany wiek 18+ i akceptacja regulaminu!");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Wprowadź poprawny wiek (liczbę całkowitą)!");
                }
            }
        });


        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main());
    }
}
