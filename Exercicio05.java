package estruturaDeRepeticao;

import java.util.Scanner;

public class Exercicio05 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int i = 0, numero, total = 0;
		while (i < 10) {
			i++;
			System.out.println("Informe o número: ");
			numero = ler.nextInt();
			total = total + numero;
		}
		System.out.println("A soma dos números é: " + total);

		ler.close();
	}

}