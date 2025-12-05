import javax.swing.*;
import java.awt.*;

public class cw extends JFrame {

    private int licznik = 0;

    public cw() {
        super("Licznik kliknięć");
        setLayout(new FlowLayout());

        JLabel label = new JLabel("Liczba kliknięć: 0");
        JButton button = new JButton("Kliknij");

        button.addActionListener(e -> {
            licznik++;
            label.setText("Liczba kliknięć: " + licznik);
        });

        add(label);
        add(button);

        setSize(500, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new cw();
    }
}
