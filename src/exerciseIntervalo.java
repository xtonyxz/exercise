import java.util.Scanner;

public class exerciseIntervalo {

	public static void main(String[] args) {
		// 0,25 / 25,50 / 50,75 / 75,100
		Scanner sc = new Scanner(System.in);

		double x, y;
		x = sc.nextDouble();
		String resultado = null;
		if (x > 75) {
			resultado = "INTERVALO [75,100]";
		} else {
			if (x > 50 ) {
				resultado = "INTERVALO [50, 75]";
			} else {
				if(x > 25) {
					resultado = "INTERVALO [25, 50]";
				} else {
					if(x < 25 && x >= 0) {
						resultado = "INTERVALO [0, 25]";
					} else {
						resultado = "FORA DO INTERVALO";
					}
				}
					
			}
		}

		System.out.println(resultado);
		sc.close();

	}

}
