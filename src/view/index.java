package view;
import javax.swing.JOptionPane;

import controller.indexController;
public class index {

	public static void main(String[] args) {
		indexController index = new indexController();
		
		int n = Integer.parseInt(JOptionPane.showInputDialog("Insira um número impar: "));
		while(n <= 0 || n%2==0) {
			n = Integer.parseInt(JOptionPane.showInputDialog("Valor inválido!! insira um número impar maior que zero: "));
		}
		
		int r = index.recursiva(n);
		
		System.out.println("O fatorial duplo de "+ n + " é: "+ r);

	}

}
