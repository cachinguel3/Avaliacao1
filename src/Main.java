import javax.swing.*;

public class Main extends JFrame {

    private JTextField areaNumero1;
    private JTextField areaNumero2;
    private JTextField areaSoma;

    public static void main(String[] args) {
        new Main().texto();
    }

    public Main() {
        super("Somar");
        setSize(300, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
    }

    public void texto() {
        JLabel numero1 = new JLabel("Numero 1");
        numero1.setBounds(10, 10, 100, 20);
        add(numero1);

        areaNumero1 = new JTextField();
        areaNumero1.setBounds(120, 10, 120, 20);
        add(areaNumero1);

        JLabel numero2 = new JLabel("Numero 2");
        numero2.setBounds(10, 40, 100, 20);
        add(numero2);

        areaNumero2 = new JTextField();
        areaNumero2.setBounds(120, 40, 120, 20);
        add(areaNumero2);

        JLabel soma = new JLabel("Soma");
        soma.setBounds(10, 70, 100, 20);
        add(soma);

        areaSoma = new JTextField();
        areaSoma.setBounds(120, 70, 120, 20);
        areaSoma.setEditable(false);
        add(areaSoma);

        JButton botao = new JButton("Somar");
        botao.setBounds(10, 100, 100, 20);
        botao.addActionListener(e -> somar());
        add(botao);

        setVisible(true);
    }

    public void somar() {
        try {
            int numero1 = Integer.parseInt(areaNumero1.getText());
            int numero2 = Integer.parseInt(areaNumero2.getText());
            int resultado = numero1 + numero2;

            areaSoma.setText(String.valueOf(resultado));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Digite apenas números válidos.");
        }
    }
}
