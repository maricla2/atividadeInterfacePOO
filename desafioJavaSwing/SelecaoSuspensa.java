package desafioJavaSwing;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SelecaoSuspensa {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Registro de Logs");
        JPanel panel = new JPanel();
        String[] niveis = {"INFO", "AVISO", "ERRO"};
        JComboBox<String> comboNivel = new JComboBox(niveis);
        JTextArea areaTexto = new JTextArea(5, 28);

        comboNivel.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String selecionado = (String) comboNivel.getSelectedItem();
                areaTexto.append("Log gerado: " + selecionado + "\n");
            }
        });

        panel.add(new JLabel("Nivel: "));
        panel.add(comboNivel);
        panel.add(new JScrollPane(areaTexto));

        frame.add(panel);
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
