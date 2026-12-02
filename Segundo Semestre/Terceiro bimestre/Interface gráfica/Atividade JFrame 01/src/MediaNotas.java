import javax.swing.*;   // Componentes da interface: JFrame, JButton, JLabel, JTextField...
import java.awt.*;      // Layouts (BorderLayout, GridLayout) e Font
import java.util.Locale; // Usado para formatar o número com vírgula (padrão brasileiro)

// "extends JFrame": a própria classe É a janela do aplicativo
public class MediaNotas extends JFrame {

    // Vetor com os 4 campos de texto onde o usuário digita as notas.
    private final JTextField[] campos = new JTextField[4];

    // JLabel que exibe a média (requisito do exercício). Começa com "---" e fica centralizado.
    private final JLabel lblResultado = new JLabel("Média: ---", SwingConstants.CENTER);

    // O construtor monta toda a interface gráfica
    public MediaNotas() {
        super("Cálculo de Média");                       // Título da janela
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  // Fechar a janela encerra o programa
        setLayout(new BorderLayout(10, 10));             // Divide a janela em regiões (centro, sul...)

        // Painel com os rótulos e campos das 4 notas
        JPanel painelNotas = new JPanel(new GridLayout(4, 2, 8, 8));
        painelNotas.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15)); // margens: topo, esq, base, dir
        for (int i = 0; i < campos.length; i++) {
            campos[i] = new JTextField(8);                        // Cria o campo de cada nota
            painelNotas.add(new JLabel("Nota " + (i + 1) + ":")); // i + 1 porque o índice começa em 0
            painelNotas.add(campos[i]);
        }

        // Botão calcular
        JButton btnCalcular = new JButton("Calcular Média");
        btnCalcular.addActionListener(e -> calcularMedia());
        getRootPane().setDefaultButton(btnCalcular); // Enter aciona o botão

        // Painel inferior com botão e resultado
        lblResultado.setFont(lblResultado.getFont().deriveFont(Font.BOLD, 18f)); // Resultado em negrito, tamanho 18
        JPanel painelSul = new JPanel(new GridLayout(2, 1, 8, 8));
        painelSul.setBorder(BorderFactory.createEmptyBorder(5, 15, 15, 15));
        painelSul.add(btnCalcular);
        painelSul.add(lblResultado);

        // Coloca os painéis na janela: notas no centro, botão + resultado embaixo
        add(painelNotas, BorderLayout.CENTER);
        add(painelSul, BorderLayout.SOUTH);

        pack();                       // Ajusta o tamanho da janela ao conteúdo
        setLocationRelativeTo(null);  // centraliza na tela
    }

    private void calcularMedia() {
        double soma = 0; // Acumula a soma das 4 notas

        // Percorre os 4 campos, um por vez
        for (int i = 0; i < campos.length; i++) {
            // entende ponto como separador decimal. Aceita vírgula ou ponto.
            String texto = campos[i].getText().trim().replace(',', '.');

            double nota;
            try {
                nota = Double.parseDouble(texto); // Converte texto em número
            } catch (NumberFormatException ex) {
                // Campo vazio ou com letras cai aqui
                erro("Nota " + (i + 1) + " inválida. Digite um número (ex.: 7,5).", campos[i]);
                return; // Interrompe o cálculo
            }

            // parseDouble aceita como números válidos.
            if (Double.isNaN(nota) || Double.isInfinite(nota) || nota < 0 || nota > 10) {
                erro("Nota " + (i + 1) + " deve estar entre 0 e 10.", campos[i]);
                return;
            }

            soma += nota;
        }

        double media = soma / campos.length;

        lblResultado.setText(String.format(Locale.forLanguageTag("pt-BR"), "Média: %.2f", media));
    }

    private void erro(String mensagem, JTextField campo) {
        lblResultado.setText("Média: ---"); // Limpa o resultado antigo
        JOptionPane.showMessageDialog(this, mensagem, "Erro", JOptionPane.ERROR_MESSAGE); // Janela de erro
        campo.requestFocusInWindow(); // Devolve o foco ao campo com problema
        campo.selectAll();            // Seleciona o texto para facilitar a correção
    }


    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new MediaNotas().setVisible(true));
    }
}