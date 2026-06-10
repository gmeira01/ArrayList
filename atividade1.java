package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class atividade1 {
	public static void main(String[] args) {

		ArrayList<Integer> numeros = new ArrayList<>();
		Scanner ler = new Scanner(System.in);
		int soma = 0;

		System.out.println("Digite 5 números inteiros:");

		for (int i = 0; i < 5; i++) {
			System.out.print("Número " + (i + 1) + ": ");
			int numero = ler.nextInt();
			numeros.add(numero);
			soma += numero;
		}

		System.out.println("Os números digitados foram: " + numeros);
		System.out.println("A soma de todos os números é: " + soma);

		ler.close();
	}

}
