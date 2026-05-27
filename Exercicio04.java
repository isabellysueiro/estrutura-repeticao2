package estruturaDeRepeticao;

import java.util.Scanner;

public class Exercicio04 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int idade, i = 0, maior = 0, menor = 0;

		while (i < 20) {
			i++;
			System.out.println("Informe as idades: ");
			idade = ler.nextInt();

			if (idade >= 18) {
				maior++;
			} else {
				menor++;
			}

		}
		System.out.println(maior + " pessoas são maiores de idade e " + menor + " pessoas são menores de idade.");

		ler.close();
	}

}