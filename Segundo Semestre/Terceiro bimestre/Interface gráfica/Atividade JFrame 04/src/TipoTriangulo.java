import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;

public class TipoTriangulo extends JFrame {

    // Campos onde o usuário digita as medidas dos 3 lados
    private final JTextField txtLado1 = new JTextField(10);
    private final JTextField txtLado2 = new JTextField(10);
    private final JTextField txtLado3 = new JTextField(10);

    // JLabel que exibe o tipo do triângulo
    private final JLabel lblResultado = new JLabel("", SwingConstants.CENTER);

    public TipoTriangulo() {
        super("Tipo de Triângulo");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel painel = new JPanel(new GridBagLayout());
        painel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Lado 1, Lado 2 e Lado 3
        adicionarLinha(painel, 0, "Lado 1:", txtLado1);
        adicionarLinha(painel, 1, "Lado 2:", txtLado2);
        adicionarLinha(painel, 2, "Lado 3:", txtLado3);

        // Resultado ao lado dos campos
        lblResultado.setPreferredSize(new Dimension(190, 25));
        GridBagConstraints cr = new GridBagConstraints();
        cr.gridx = 2;
        cr.gridy = 0;
        cr.gridheight = 3;
        cr.insets = new Insets(4, 20, 4, 6);
        painel.add(lblResultado, cr);

        // Botão abaixo dos campos
        JButton btnVerificar = new JButton("Verificar Tipo");
        btnVerificar.addActionListener(e -> verificar());
        getRootPane().setDefaultButton(btnVerificar); // Enter aciona o botão

        GridBagConstraints cb = new GridBagConstraints();
        cb.gridx = 0;
        cb.gridy = 3;
        cb.gridwidth = 2;
        cb.fill = GridBagConstraints.HORIZONTAL;
        cb.insets = new Insets(10, 6, 4, 6);
        painel.add(btnVerificar, cb);

        add(painel);

        pack();
        setLocationRelativeTo(null); // centraliza na tela
    }

    // Adiciona uma linha "rótulo + campo" no painel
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

    private void verificar() {
        // Lê e valida os 3 lados
        BigDecimal l1 = lerLado(txtLado1, "Lado 1");
        if (l1 == null) return;
        BigDecimal l2 = lerLado(txtLado2, "Lado 2");
        if (l2 == null) return;
        BigDecimal l3 = lerLado(txtLado3, "Lado 3");
        if (l3 == null) return;

        boolean formaTriangulo = l1.add(l2).compareTo(l3) > 0
                && l1.add(l3).compareTo(l2) > 0
                && l2.add(l3).compareTo(l1) > 0;

        if (!formaTriangulo) {
            lblResultado.setText("Não forma um triângulo");
            return;
        }

        // Compara os lados dois a dois
        boolean l1igualL2 = l1.compareTo(l2) == 0;
        boolean l1igualL3 = l1.compareTo(l3) == 0;
        boolean l2igualL3 = l2.compareTo(l3) == 0;

        if (l1igualL2 && l2igualL3) {
            lblResultado.setText("Triângulo Equilátero");   // 3 lados iguais
        } else if (l1igualL2 || l1igualL3 || l2igualL3) {
            lblResultado.setText("Triângulo Isósceles");    // 2 lados iguais
        } else {
            lblResultado.setText("Triângulo Escaleno");     // 3 lados diferentes
        }
    }

    // Lê um lado do campo (aceita vírgula ou ponto). Retorna null se for inválido.
    // Usa BigDecimal para comparar os lados com exatidão (sem erros de arredondamento do double).
    private BigDecimal lerLado(JTextField campo, String nome) {
        String texto = campo.getText().trim();

        // Aceita apenas números positivos simples
        if (!texto.matches("\\d+([.,]\\d+)?")) {
            erro(nome + " inválido. Digite um número positivo (ex.: 6 ou 4,5).", campo);
            return null;
        }

        BigDecimal valor = new BigDecimal(texto.replace(',', '.'));

        if (valor.signum() <= 0) { // zero
            erro(nome + " deve ser maior que zero.", campo);
            return null;
        }
        return valor;
    }

    private void erro(String mensagem, JTextField campo) {
        lblResultado.setText(""); // Limpa o resultado antigo
        JOptionPane.showMessageDialog(this, mensagem, "Erro", JOptionPane.ERROR_MESSAGE);
        campo.requestFocusInWindow();
        campo.selectAll();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TipoTriangulo().setVisible(true));
    }
}