package desafioJavaSwing;
import javax.swing.*;
import java.awt.event.*;

public class FormularioMestre {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Cadastro de Usuário");
        JPanel panel = new JPanel();

        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JTextField txtNome = new JTextField(15);

        JComboBox<String> cmbCampus = new JComboBox<>(
                new String[]{"Juazeiro", "Petrolina", "Salgueiro", "Senhor do Bonfim", "São Raimundo Nonato"}
        );

        JCheckBox chkTermos = new JCheckBox("Aceito os termos");
        JButton btnSalvar = new JButton("Registrar");

        btnSalvar.addActionListener(e -> {
            if (chkTermos.isSelected()) {
                String nome = txtNome.getText();
                String msg = "Nome registrado: " + nome +
                        " salvo no campus " + cmbCampus.getSelectedItem();

                JOptionPane.showMessageDialog(frame, msg);
            } else {
                JOptionPane.showMessageDialog(
                        frame,
                        "Aceite os termos primeiro!",
                        "Erro",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        panel.add(new JLabel("Nome Completo:"));
        panel.add(txtNome);

        panel.add(new JLabel("Campus:"));
        panel.add(cmbCampus);

        panel.add(chkTermos);
        panel.add(btnSalvar);

        frame.add(panel);
        frame.setSize(250, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
