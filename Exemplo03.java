package ArrayList;

import java.util.ArrayList;
import java.util.Arrays;

public class Exemplo03 {
	public static void main(String[] args) {

		String[] disciplinas = { "matemática", "filosofia", "história", "física" };
		ArrayList<String> novaListas = new ArrayList<String>(Arrays.asList(disciplinas));
		novaListas.add("geografia");
		novaListas.add("língua inglesa");

		for (String i : novaListas) {
			System.out.println("Disciplina: " + i);
		}
	}
}
