// Fazer uma função recursiva que receba 2 números inteiros positivos e apresente o MDC desses números.

package view;

import javax.swing.JOptionPane;
import controller.RecursividadeL205Controller;

public class RecursividadeL205View {

	public static void main(String[] args) {
		
		RecursividadeL205Controller m = new RecursividadeL205Controller();
		int aux;
		int a = Integer.parseInt(JOptionPane.showInputDialog("Digite o primeiro número inteiro positivo: "));
		while (a <= 0) {
			Mensagem();
			a = Integer.parseInt(JOptionPane.showInputDialog("Digite o primeiro número inteiro positivo: "));

		}
		int b = Integer.parseInt(JOptionPane.showInputDialog("Digite o segundo número inteiro positivo: "));
		while (b <= 0) {
			Mensagem();
			b = Integer.parseInt(JOptionPane.showInputDialog("Digite o segundo número inteiro positivo: "));
		}
		if (a > b) {
			aux = a;
			a = b;
			b = aux;
		}
		int ref = a;
		JOptionPane.showMessageDialog(null, "O MDC de " +a+ " e " +b+ " é " + m.MDC(a, b, ref));
	}
	
	public static void Mensagem() {
		JOptionPane.showMessageDialog(null, "Este não é um valor válido!");
	}

}
