package cinema;

import java.util.Scanner;

public class CinemaTest {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Cinema cinema = new Cinema();

		// si chiede il numero finche' il setter non accetta un valore valido
		do {
			System.out.println("Quanti spettatori? (da 1 a 300)");
			cinema.setSpettatori(sc.nextInt());
		} while (cinema.getSpettatori() == 0);

		cinema.assegnaPosti();
		cinema.stampaRiepilogo();

		sc.close();
		System.exit(0);
	}
}