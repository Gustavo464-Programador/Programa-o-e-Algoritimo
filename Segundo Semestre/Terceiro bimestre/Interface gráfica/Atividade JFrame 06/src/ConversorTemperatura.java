import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;

public class ConversorTemperatura extends JFrame {

    // Menor temperatura possível (zero absoluto): -273,15 °C = 0 K
    private static final BigDecimal ZERO_ABSOLUTO = new BigDecimal("-273.15");

    // Campo de entrada (Celsius) e campos de resultado (Fahrenheit e Kelvin)
    private final JTextField txtCelsius = new JTextField(12);
    private final JTextField txtFahrenheit = new JTextField(12);
    private final JTextField txtKelvin = new JTextField(12);

    public ConversorTemperatura() {
        super("Conversor de Temperatura");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Título em azul e negrito, como na imagem
        JLabel lblTitulo = new JLabel("Conversor de Temperatura", SwingConstants.CENTER);
        lblTitulo.setFont(lblTitulo.getFont().deriveFont(Font.BOLD, 14f));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(25, 10, 5, 10));

        // Painel com os 3 rótulos e campos
        JPanel painelCampos = new JPanel(new GridBagLayout());
        painelCampos.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));

        // Os campos de resultado são somente leitura (fundo branco, como na imagem)
        txtFahrenheit.setEditable(false);
        txtKelvin.setEditable(false);
        txtFahrenheit.setBackground(Color.WHITE);
        txtKelvin.setBackground(Color.WHITE);

        adicionarLinha(painelCampos, 0, "Graus Celsius", txtCelsius);
        adicionarLinha(painelCampos, 1, "Graus Fahrenheit", txtFahrenheit);
        adicionarLinha(painelCampos, 2, "Graus Kelvin", txtKelvin);

        // Botão centralizado embaixo
        JButton btnConverte = new JButton("Converte");
        btnConverte.addActionListener(e -> converter());
        getRootPane().setDefaultButton(btnConverte); // Enter aciona o botão

        JPanel painelBotao = new JPanel(new FlowLayout(FlowLayout.CENTER));
        painelBotao.setBorder(BorderFactory.createEmptyBorder(5, 10, 25, 10));
        painelBotao.add(btnConverte);

        add(lblTitulo, BorderLayout.NORTH);
        add(painelCampos, BorderLayout.CENTER);
        add(painelBotao, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null); // centraliza na tela
    }

    // Adiciona uma linha "rótulo + campo" no painel
    private void adicionarLinha(JPanel painel, int linha, String texto, JTextField campo) {
        JLabel rotulo = new JLabel(texto);
        rotulo.setFont(rotulo.getFont().deriveFont(Font.BOLD, 12f));

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(10, 10, 10, 10);
        c.gridy = linha;

        c.gridx = 0;
        c.anchor = GridBagConstraints.WEST;
        painel.add(rotulo, c);

        c.gridx = 1;
        c.weightx = 1.0;
        c.fill = GridBagConstraints.HORIZONTAL;
        painel.add(campo, c);
    }

    private void converter() {
        String texto = txtCelsius.getText().trim();

        // Aceita números (com sinal negativo e decimais): 25, -10, 36.5 ou 36,5
        if (!texto.matches("-?\\d+([.,]\\d+)?")) {
            erro("Temperatura inválida. Digite um número (ex.: 25, -10 ou 36,5).");
            return;
        }

        // BigDecimal evita erros de arredondamento do double nas contas decimais
        BigDecimal celsius = new BigDecimal(texto.replace(',', '.'));

        // Nenhuma temperatura pode ser menor que o zero absoluto
        if (celsius.compareTo(ZERO_ABSOLUTO) < 0) {
            erro("A temperatura não pode ser menor que o zero absoluto (-273,15 °C).");
            return;
        }

        // F = (C × 9/5) + 32   →   9/5 = 1,8
        BigDecimal fahrenheit = celsius.multiply(new BigDecimal("1.8")).add(new BigDecimal("32"));

        // K = C + 273,15
        BigDecimal kelvin = celsius.add(new BigDecimal("273.15"));

        txtFahrenheit.setText(formatar(fahrenheit));
        txtKelvin.setText(formatar(kelvin));
    }

    // Remove zeros à direita e usa vírgula: 77.0 vira "77" e 298.15 vira "298,15"
    private String formatar(BigDecimal valor) {
        return valor.stripTrailingZeros().toPlainString().replace('.', ',');
    }

    private void erro(String mensagem) {
        // Limpa resultados antigos
        txtFahrenheit.setText("");
        txtKelvin.setText("");
        JOptionPane.showMessageDialog(this, mensagem, "Erro", JOptionPane.ERROR_MESSAGE);
        txtCelsius.requestFocusInWindow();
        txtCelsius.selectAll();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ConversorTemperatura().setVisible(true));
    }
}