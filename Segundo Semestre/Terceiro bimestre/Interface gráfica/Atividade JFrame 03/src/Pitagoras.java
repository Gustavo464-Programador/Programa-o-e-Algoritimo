import javax.swing.*;
import java.awt.*;

public class Pitagoras extends JFrame {

    // Campos onde o usuário digita os dois catetos
    private final JTextField txtA = new JTextField(10);
    private final JTextField txtB = new JTextField(10);

    // JLabel que exibe o resultado (hipotenusa)
    private final JLabel lblResultado = new JLabel("Hipotenusa: ---", SwingConstants.CENTER);

    public Pitagoras() {
        super("Teorema de Pitágoras");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Título com a fórmula no topo
        JLabel lblTitulo = new JLabel("h² = a² + b²", SwingConstants.CENTER);
        lblTitulo.setFont(lblTitulo.getFont().deriveFont(Font.BOLD, 18f));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

        // Painel com os rótulos e campos dos catetos
        JPanel painelCampos = new JPanel(new GridLayout(2, 2, 8, 8));
        painelCampos.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        painelCampos.add(new JLabel("Cateto a:"));
        painelCampos.add(txtA);
        painelCampos.add(new JLabel("Cateto b:"));
        painelCampos.add(txtB);

        // Botão calcular
        JButton btnCalcular = new JButton("Calcular Hipotenusa");
        btnCalcular.addActionListener(e -> calcular());
        getRootPane().setDefaultButton(btnCalcular); // Enter aciona o botão

        // Painel inferior com botão e resultado
        lblResultado.setFont(lblResultado.getFont().deriveFont(Font.BOLD, 16f));
        JPanel painelSul = new JPanel(new GridLayout(2, 1, 8, 8));
        painelSul.setBorder(BorderFactory.createEmptyBorder(5, 15, 15, 15));
        painelSul.add(btnCalcular);
        painelSul.add(lblResultado);

        add(lblTitulo, BorderLayout.NORTH);
        add(painelCampos, BorderLayout.CENTER);
        add(painelSul, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null); // centraliza na tela
    }

    private void calcular() {
        // Lê e valida os dois catetos
        Double lidoA = lerCateto(txtA, "Cateto a");
        if (lidoA == null) return;
        Double lidoB = lerCateto(txtB, "Cateto b");
        if (lidoB == null) return;

        double a = lidoA;
        double b = lidoB;

        // Teorema de Pitágoras: h = √(a² + b²), usando Math.sqrt()
        double hipotenusa = Math.sqrt(a * a + b * b);

        // Valores enormes podem estourar o limite do double
        if (Double.isInfinite(hipotenusa)) {
            erro("Os valores informados são grandes demais para o cálculo.", txtA);
            return;
        }

        lblResultado.setText("Hipotenusa: " + hipotenusa);
    }

    // Lê um cateto do campo (aceita vírgula ou ponto). Retorna null se for inválido.
    private Double lerCateto(JTextField campo, String nome) {
        String texto = campo.getText().trim().replace(',', '.');
        try {
            double valor = Double.parseDouble(texto);
            if (Double.isNaN(valor) || Double.isInfinite(valor) || valor <= 0) {
                erro(nome + " deve ser um número maior que zero.", campo);
                return null;
            }
            return valor;
        } catch (NumberFormatException ex) {
            erro(nome + " inválido. Digite um número (ex.: 3 ou 4,5).", campo);
            return null;
        }
    }

    private void erro(String mensagem, JTextField campo) {
        lblResultado.setText("Hipotenusa: ---"); // Limpa o resultado antigo
        JOptionPane.showMessageDialog(this, mensagem, "Erro", JOptionPane.ERROR_MESSAGE);
        campo.requestFocusInWindow();
        campo.selectAll();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Pitagoras().setVisible(true));
    }
}