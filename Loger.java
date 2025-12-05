import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;

public class Loger extends JFrame {

    private JTextArea logArea;
    private HashMap<Character, Integer> licznikZnakow = new HashMap<>();

    public Loger() {
        super("Aplikacja Diagnostyczna Zdarzeń");

        setLayout(new BorderLayout());


        logArea = new JTextArea();
        logArea.setEditable(false);

        JScrollPane scroll = new JScrollPane(logArea);
        add(scroll, BorderLayout.CENTER);


        JButton clearBtn = new JButton("Wyczyść logi");


        clearBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                logArea.setText("");
            }
        });

        add(clearBtn, BorderLayout.SOUTH);


        logArea.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                log("MYSZ: Kliknięcie w: " + e.getX() + ", " + e.getY());
            }
        });


        logArea.addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();

                licznikZnakow.put(c, licznikZnakow.getOrDefault(c, 0) + 1);
                int ile = licznikZnakow.get(c);

                log("KLAWISZ: Wpisano: '" + c + "' (" + ile + " raz/y)");
            }

            @Override public void keyPressed(KeyEvent e) {}
            @Override public void keyReleased(KeyEvent e) {}
        });


        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {

                int opcja = JOptionPane.showConfirmDialog(
                        Loger.this,
                        "Czy na pewno chcesz zamknąć?",
                        "Potwierdzenie",
                        JOptionPane.YES_NO_OPTION
                );

                if (opcja == JOptionPane.YES_OPTION) {
                    dispose();
                }
            }
        });

        setSize(600, 500);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        setVisible(true);
    }

    private void log(String text) {
        logArea.append(text + "\n");
    }

    public static void main(String[] args) {
        new Loger();
    }
}
