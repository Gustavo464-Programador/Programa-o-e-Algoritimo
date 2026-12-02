import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class CalculoIMC extends JFrame {

    // Limites da classificação
    private static final BigDecimal LIMITE_ABAIXO = new BigDecimal("18.5"); // abaixo disso: abaixo do peso
    private static final BigDecimal LIMITE_ACIMA = new BigDecimal("25");    // a partir disso: acima do peso ideal

    // Campos de entrada
    private final JTextField txtPeso = new JTextField(10);
    private final JTextField txtAltura = new JTextField(10);

    // JLabels de resultado: valor do IMC e classificação
    private final JLabel lblImc = new JLabel("IMC: ---", SwingConstants.CENTER);
    private final JLabel lblClassificacao = new JLabel(" ", SwingConstants.CENTER);

    public CalculoIMC() {
        super("Cálculo do IMC");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Título
        JLabel lblTitulo = new JLabel("Cálculo do IMC", SwingConstants.CENTER);
        lblTitulo.setFont(lblTitulo.getFont().deriveFont(Font.BOLD, 18f));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));

        // Painel com peso e altura
        JPanel painelCampos = new JPanel(new GridLayout(2, 2, 8, 8));
        painelCampos.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        painelCampos.add(new JLabel("Peso (kg):"));
        painelCampos.add(txtPeso);
        painelCampos.add(new JLabel("Altura (m):"));
        painelCampos.add(txtAltura);

        // Botão calcular
        JButton btnCalcular = new JButton("Calcular IMC");
        btnCalcular.addActionListener(e -> calcular());
        getRootPane().setDefaultButton(btnCalcular); // Enter aciona o botão

        // Painel inferior: botão + resultados
        lblImc.setFont(lblImc.getFont().deriveFont(Font.BOLD, 16f));
        lblClassificacao.setFont(lblClassificacao.getFont().deriveFont(Font.BOLD, 16f));
        JPanel painelSul = new JPanel(new GridLayout(3, 1, 8, 8));
        painelSul.setBorder(BorderFactory.createEmptyBorder(5, 15, 15, 15));
        painelSul.add(btnCalcular);
        painelSul.add(lblImc);
        painelSul.add(lblClassificacao);

        add(lblTitulo, BorderLayout.NORTH);
        add(painelCampos, BorderLayout.CENTER);
        add(painelSul, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null); // centraliza na tela
    }

    private void calcular() {
        // Lê e valida peso e altura
        BigDecimal peso = lerValor(txtPeso, "Peso", "70 ou 70,5", new BigDecimal("500"), "kg");
        if (peso == null) return;
        BigDecimal altura = lerValor(txtAltura, "Altura", "1,75", new BigDecimal("3"), "m");
        if (altura == null) return;

        // IMC = peso ÷ (altura × altura), arredondado para 2 casas decimais
        BigDecimal imc = peso.divide(altura.multiply(altura), 2, RoundingMode.HALF_UP);

        // Classificação (feita com o mesmo valor que aparece na tela)
        String classificacao;
        if (imc.compareTo(LIMITE_ABAIXO) < 0) {
            classificacao = "Abaixo do peso";
        } else if (imc.compareTo(LIMITE_ACIMA) < 0) {
            classificacao = "Peso ideal";
        } else {
            classificacao = "Acima do peso ideal";
        }

        lblImc.setText("IMC: " + imc.toPlainString());
        lblClassificacao.setText(classificacao);
    }

    // Lê um número positivo do campo (aceita vírgula ou ponto). Retorna null se for inválido.
    // Usa BigDecimal para evitar erros de arredondamento do double.
    private BigDecimal lerValor(JTextField campo, String nome, String exemplo,
                                BigDecimal maximo, String unidade) {
        String texto = campo.getText().trim();

        // Aceita apenas números positivos simples: 70, 70.5 ou 70,5
        if (!texto.matches("\\d+([.,]\\d+)?")) {
            erro(nome + " inválido. Digite um número positivo (ex.: " + exemplo + ").", campo);
            return null;
        }

        BigDecimal valor = new BigDecimal(texto.replace(',', '.'));

        if (valor.signum() <= 0 || valor.compareTo(maximo) > 0) {
            erro(nome + " deve ser maior que zero e no máximo " + maximo + " " + unidade
                    + ". Exemplo: " + exemplo + ".", campo);
            return null;
        }
        return valor;
    }

    private void erro(String mensagem, JTextField campo) {
        // Limpa resultados antigos
        lblImc.setText("IMC: ---");
        lblClassificacao.setText(" ");
        JOptionPane.showMessageDialog(this, mensagem, "Erro", JOptionPane.ERROR_MESSAGE);
        campo.requestFocusInWindow();
        campo.selectAll();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CalculoIMC().setVisible(true));
    }
}