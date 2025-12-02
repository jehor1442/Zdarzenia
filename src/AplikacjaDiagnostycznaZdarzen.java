
import javax.swing.*;

import java.awt.*;
import java.awt.event.*;




public class AplikacjaDiagnostycznaZdarzen extends JFrame
{

    JTextArea log; int licznik = 0;
    public AplikacjaDiagnostycznaZdarzen(){
        super("Loger zdarzeń");
        setSize(600,400);
        setLocationRelativeTo(null);


        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        log = new JTextArea();
        JScrollPane scroll = new JScrollPane(log);


        JButton clear = new JButton("Wyczyść");


        clear.addActionListener(e -> log.setText(""));


        log.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {

                log.append("MYSZ: " + e.getX() + ", " + e.getY() + "\n"); }


        }
        );



        log.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                licznik++;
                log.append("KLAWISZ: '" + e.getKeyChar() + "' (razem: " + licznik + ")\n");
              }

        });


        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e)
            {
                int x = JOptionPane.showConfirmDialog(null, "Zamknąć?", "", JOptionPane.YES_NO_OPTION);
                if (x == JOptionPane.YES_OPTION) System.exit(0);
            }

        }
        );


        add(scroll, BorderLayout.CENTER);
        add(clear, BorderLayout.SOUTH);
        setVisible(true); }



    public static void main(String[] args)
     {
        new AplikacjaDiagnostycznaZdarzen();
    }

}



