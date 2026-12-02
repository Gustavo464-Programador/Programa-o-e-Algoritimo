import javax.swing.*;
import java.awt.*;

public class Bhaskara extends JFrame {

    // Campos de entrada (a, b, c) e de saída (x' e x'')
    private final JTextField txtA = new JTextField(10);
    private final JTextField txtB = new JTextField(10);
    private final JTextField txtC = new JTextField(10);
    private final JTextField txtX1 = new JTextField(10);
    private final JTextField txtX2 = new JTextField(10);

    public Bhaskara() {
        super("Fórmula de Bhaskara");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Título e equação no topo
        JLabel lblTitulo = new JLabel("Fórmula de Bhaskara", SwingConstants.CENTER);
        lblTitulo.setFont(lblTitulo.getFont().deriveFont(Font.BOLD, 18f));
        JLabel lblEquacao = new JLabel("ax² + bx + c = 0", SwingConstants.CENTER);

        JPanel painelTitulo = new JPanel(new GridLayout(2, 1));
        painelTitulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        painelTitulo.add(lblTitulo);
        painelTitulo.add(lblEquacao);

        // Formulário: a, b, c, botão, x' e x''
        JPanel painelForm = new JPanel(new GridBagLayout());
        painelForm.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));

        adicionarLinha(painelForm, 0, "Valor de a", txtA);
        adicionarLinha(painelForm, 1, "Valor de b", txtB);
        adicionarLinha(painelForm, 2, "Valor de c", txtC);

        // Botão ocupando as duas colunas
        JButton btnCalcular = new JButton("Calcular");
        btnCalcular.addActionListener(e -> calcular());
        getRootPane().setDefaultButton(btnCalcular); // Enter aciona o botão

        GridBagConstraints cb = new GridBagConstraints();
        cb.gridx = 0;
        cb.gridy = 3;
        cb.gridwidth = 2;
        cb.fill = GridBagConstraints.HORIZONTAL;
        cb.insets = new Insets(8, 6, 8, 6);
        painelForm.add(btnCalcular, cb);

        // Campos de resultado: só leitura
        txtX1.setEditable(false);
        txtX2.setEditable(false);
        adicionarLinha(painelForm, 4, "x'", txtX1);
        adicionarLinha(painelForm, 5, "x''", txtX2);

        add(painelTitulo, BorderLayout.NORTH);
        add(painelForm, BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null); // centraliza na tela
    }

    // Adiciona uma linha "rótulo + campo" no painel de formulário
    private void adicionarLinha(JPanel painel, int linha, String texto, JTextField campo) {
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 6, 4, 6);
        c.gridy = linha;

        c.gridx = 0;
        c.anchor = GridBagConstraints.WEST;
        painel.add(new JLabel(texto), c);

        c.gridx = 1;
        c.weightx = 1.0;
        c.fill = GridBagConstraints.HORIZONTAL;
        painel.add(campo, c);
    }

    private void calcular() {
        // Limpa resultados anteriores
        txtX1.setText("");
        txtX2.setText("");

        // Leitura e validação dos três coeficientes
        Double lidoA = lerNumero(txtA, "a");
        if (lidoA == null) return;
        Double lidoB = lerNumero(txtB, "b");
        if (lidoB == null) return;
        Double lidoC = lerNumero(txtC, "c");
        if (lidoC == null) return;

        double a = lidoA;
        double b = lidoB;
        double c = lidoC;

        // Se a = 0, a equação não é do 2º grau (e haveria divisão por zero)
        if (a == 0) {
            erro("O valor de a deve ser diferente de zero.", txtA);
            return;
        }

        // Delta = b² - 4ac
        double delta = b * b - 4 * a * c;

        if (Double.isNaN(delta) || Double.isInfinite(delta)) {
            erro("Os valores informados são grandes demais para o cálculo.", txtA);
            return;
        }

        // Delta negativo: não existem raízes reais
        if (delta < 0) {
            JOptionPane.showMessageDialog(this,
                    "Delta = " + delta + " (negativo).\nA equação não possui raízes reais.",
                    "Sem raízes reais", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // x = (-b ± √delta) / 2a
        // O "+ 0.0" evita que apareça "-0.0" quando o resultado é zero
        double raiz = Math.sqrt(delta);
        double x1 = (-b + raiz) / (2 * a) + 0.0;
        double x2 = (-b - raiz) / (2 * a) + 0.0;

        // Exibe o valor direto, sem formatação (ex.: 15.0 e 3.0)
        txtX1.setText(String.valueOf(x1));
        txtX2.setText(String.valueOf(x2));
    }

    // Lê um número de um campo (aceita vírgula ou ponto). Retorna null se for inválido.
    private Double lerNumero(JTextField campo, String nome) {
        String texto = campo.getText().trim().replace(',', '.');
        try {
            double valor = Double.parseDouble(texto);
            if (Double.isNaN(valor) || Double.isInfinite(valor)) {
                erro("Valor de " + nome + " inválido. Digite um número (ex.: -18 ou 2,5).", campo);
                return null;
            }
            return valor;
        } catch (NumberFormatException ex) {
            erro("Valor de " + nome + " inválido. Digite um número (ex.: -18 ou 2,5).", campo);
            return null;
        }
    }

    private void erro(String mensagem, JTextField campo) {
        JOptionPane.showMessageDialog(this, mensagem, "Erro", JOptionPane.ERROR_MESSAGE);
        campo.requestFocusInWindow();
        campo.selectAll();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Bhaskara().setVisible(true));
    }
}