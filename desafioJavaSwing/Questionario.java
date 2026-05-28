package desafioJavaSwing;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Questionario {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Questionário");
        JPanel panel = new JPanel();
        JRadioButton rbMatutino = new JRadioButton("Matutino");
        JRadioButton rbNoturno = new JRadioButton("Noturno");
        ButtonGroup grupoTurno = new ButtonGroup();
        grupoTurno.add(rbMatutino);
        grupoTurno.add(rbNoturno); // Garante escolha única
        JCheckBox chkJava = new JCheckBox("Sabe Java?");
        JButton btnEnviar = new JButton("Verificar");

        btnEnviar.addActionListener(e ->  {
            String turno = rbMatutino.isSelected() ? "Matutino" : "Noturno";
            boolean sabeJava = chkJava.isSelected();
            System.out.println("Turno: " + turno + " | Java: " + sabeJava);
        });

        panel.add(rbMatutino);
        panel.add(rbNoturno);
        panel.add(chkJava);
        panel.add(btnEnviar);

        frame.add(panel);
        frame.setSize(250, 150);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
