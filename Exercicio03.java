package estruturaDeRepeticao;

import java.util.Scanner;

public class Exercicio03 {

	public static void main(String[] args) {
		try (Scanner ler = new Scanner(System.in)) {
			String nome;
			int i = 0;

			System.out.println("Informe o seu nome: ");
			nome = ler.next();

			while (i < 10) {
				i = i + 1;
				System.out.println(nome);
			}
		}

	}

}