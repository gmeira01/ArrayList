package ArrayList;

import java.util.ArrayList;

public class Exemplo04 {
	public static void main(String[] args) {

		ArrayList<Long> numeros = new ArrayList<>();

		numeros.add((long) 10);
		numeros.add((long) 20);

		System.out.println(numeros.get(0));
		System.out.println(numeros.get(1));

		numeros.set(1, (long) 25);
		System.out.println(numeros.get(1));

		numeros.remove(0);
		System.out.println(numeros.get(0));

		System.out.println(numeros.size());

	}
}
