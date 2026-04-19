import java.util.Scanner;

public class TiposDeExercicios {

	public static void main(String[] args) {

		int x, z;

		Scanner sc = new Scanner(System.in);

		x = sc.nextInt();

		if (x < 0) {
			
			System.out.println("NEGATIVO");
			
		} else {
			System.out.println("POSITIVO");
		}

		sc.close();
	}

}
