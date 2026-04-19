import java.util.Scanner;

public class mercadoAPagar {

	public static void main(String[] args) {
	// O programa deve conter o código de um item;
	// e a quantidade deste item;
	// Calcular e mostrar o valor a pagar.
		
		Scanner sc = new Scanner(System.in);
		Double x, y;
		
		x = sc.nextDouble();
		y = sc.nextDouble();
		int z;
		if(x == 1) {
			System.out.println("TOTAL:" + 4 * y);
		}else {
			if(x == 2) {
				System.out.println("TOTAL: " + 4.5 * y);
			}else {
				if(x == 3) {
					System.out.println("TOTAL: " + 5 * y);
				}else {
					if(x == 4) {
						System.out.println("TOTAL: " + 2 * y);
					}else {
						if(x == 5) {
							System.out.println("TOTAL" + 1.5 * y);
						}
					}
				}
			}
		}
		
		
		sc.close();
	}

}
