package desafioJavaSwing;

import java.awt.event.*;
import javax.swing.*;

public class Trabalhador {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Processamento");
        JPanel panel = new JPanel();

        JProgressBar barra = new JProgressBar(0, 100);
        barra.setStringPainted(true);

        JButton btnIniciar = new JButton("Baixar Dados");

        btnIniciar.addActionListener(e -> {
            btnIniciar.setEnabled(false);

            Timer timer = new Timer(50, new ActionListener() {
                int progresso = 0;

                public void actionPerformed(ActionEvent evt) {
                    progresso += 5;
                    barra.setValue(progresso);

                    if (progresso >= 100) {
                        ((Timer) evt.getSource()).stop();
                        btnIniciar.setEnabled(true);
                    }
                }
            });

            timer.start();
        });

        panel.add(barra);
        panel.add(btnIniciar);

        frame.add(panel);
        frame.setSize(250, 100);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
