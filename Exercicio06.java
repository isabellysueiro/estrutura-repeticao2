package estruturaDeRepeticao;

import java.util.Scanner;

public class Exercicio06 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		String nome;
		int valor, i = 0;

		System.out.println("Informe seu nome: ");
		nome = ler.next();
		System.out.println("Informe seu número: ");
		valor = ler.nextInt();

		while (i < valor) {
			System.out.println(nome);
			i++;

		}
		ler.close();
	}
}