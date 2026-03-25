

import javax.swing.JOptionPane;

public class main {

    public static void main(String[] args) {
        String nome, categoria;
        double p, precofinal;
        nome = JOptionPane.showInputDialog("Digite o seu nome: ");
        p = Double.parseDouble(JOptionPane.showInputDialog("Insira o valor do produto:"));
        categoria = JOptionPane.showInputDialog("Qual categoria do produto:"
                + "\na - 10%"
                + "\nb - 15%"
                + "\nc - 20%"
                + "\nd - 25%"
                + "\ne - 50%");
        switch (categoria) {
            case "a":
                precofinal = p - p * 0.10;
                JOptionPane.showMessageDialog(null, "O VALOR TOTAL É: R$ " + precofinal);
                break;
            case "b":
                precofinal = p - p * 0.15;
                  JOptionPane.showMessageDialog(null, "O VALOR TOTAL É: R$ " + precofinal);
                break;
            case "c":
                precofinal = p - p * 0.20;
                  JOptionPane.showMessageDialog(null, "O VALOR TOTAL É: R$ " + precofinal);
                break;
            case "d":
                precofinal = p - p * 0.25;
                  JOptionPane.showMessageDialog(null, "O VALOR TOTAL É: R$ " + precofinal);
                break;
            case "e":
                precofinal = p - p * 0.50;
                  JOptionPane.showMessageDialog(null, "O VALOR TOTAL É: R$ " + precofinal);
                break;
            default:
                JOptionPane.showMessageDialog(null, "PRODUTO INVÁLIDO");

                

        }
    }
}
