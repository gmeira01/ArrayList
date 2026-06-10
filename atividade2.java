package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class atividade2 {
	public static void main(String[] args) {

		ArrayList<Integer> numeros = new ArrayList<>();
		Scanner ler = new Scanner(System.in);

		System.out.println("Digite 5 números inteiros:");
		for (int i = 0; i < 5; i++) {
			numeros.add(ler.nextInt());
		}

		System.out.println("Números pares:");
		for (int numero : numeros) {
			if (numero % 2 == 0) {
				System.out.println(numero);
			}
		}

		ler.close();
	}

}
