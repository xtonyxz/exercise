import java.util.Scanner;

public class multiplos {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		int x, y;

		x = sc.nextInt();
		y = sc.nextInt();

		if (x % 2 == 0 && y % 2 == 0) {
			System.out.println("SÂO MULTIPLOS");
		} else {
			System.out.println("NÃO SÃO MULTIPLOS");
		}

		sc.close();

	}

}
