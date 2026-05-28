package desafioJavaSwing;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/*
    JPanel (Área de agrupamento)
    JTextField (Entrada de texto)
    JButton (Ação de clique)
    JDialog (Janela modal superior)
    JPasswordField (Texto mascarado)
    JRadioButton (Escolha única)
    ButtonGroup (Agrupador lógico)
    JCheckBox (Múltiplas escolhas)
*/
public class QuebraGelo {
    public static void main(String[] args) {
        JFrame frame = new JFrame("O quebra-gelo");
        JPanel panel = new JPanel();
        JTextField txtNome =  new JTextField(15);
        JButton button = new JButton("Saudar");

        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(frame, "Bem-vindo(a), " + txtNome.getText());
            }
        });

        panel.add(new JLabel("Nome:"));
        panel.add(txtNome);
        panel.add(button);

        frame.add(panel);
        frame.setSize(300, 100);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
