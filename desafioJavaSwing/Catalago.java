package desafioJavaSwing;

import javax.swing.*;
import java.awt.*;

public class Catalago {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Catálogo de Cursos");
        JPanel panel = new JPanel();

        String[] cursos = {"Ciência da Computação", "Engenharia", "Medicina", "Medicina Veterinaria", "Administração", "Biologia", "Biomedicina"};
        JList<String> listaCursos = new JList<>(cursos);
        listaCursos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JButton btnMatricular = new JButton("Matricular");

        btnMatricular.addActionListener(e -> {
            String curso = listaCursos.getSelectedValue();
            if (curso != null) {
                JOptionPane.showMessageDialog(frame, "Matrícula em: " + curso);
            }
        });

        panel.add(new JScrollPane(listaCursos));
        panel.add(btnMatricular);

        frame.add(panel);
        frame.setSize(250, 150);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}