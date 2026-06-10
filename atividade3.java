package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class atividade3 {
	public static void main(String[] args) {

		ArrayList<Integer> numeros = new ArrayList<>();
		Scanner ler = new Scanner(System.in);

		System.out.print("Quantos números deseja inserir? ");
		int quantidade = ler.nextInt();

		for (int i = 0; i < quantidade; i++) {
			System.out.print("Digite o número " + (i + 1) + ": ");
			numeros.add(ler.nextInt());
		}

		int naoPositivos = 0;

		for (int numero : numeros) {
			if (numero <= 0) {
				naoPositivos++;
			}
		}

		if (naoPositivos == 0) {
			System.out.println("Todos os números são positivos.");
		} else {
			System.out.println("Nem todos os números são positivos.");
		}

		ler.close();
	}

}
