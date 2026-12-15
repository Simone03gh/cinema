package cinema;

public class Cinema {

	// il numero di spettatori e' incapsulato: si cambia solo con il setter
	private int spettatori;

	// ogni zona ha 100 posti: negli array si salvano i numeri dei biglietti
	private int[] sinistra = new int[100];
	private int[] centrale = new int[100];
	private int[] destra = new int[100];

	// posti occupati in ciascuna zona
	private int postiSinistra;
	private int postiCentrale;
	private int postiDestra;

	public int getSpettatori() {
		return spettatori;
	}

	// il setter accetta solo valori da 1 a 300 (i posti della sala)
	public void setSpettatori(int spettatori) {
		if (spettatori >= 1 && spettatori <= 300) {
			this.spettatori = spettatori;
		} else {
			System.out.println("Numero non valido: la sala ha 300 posti, inserisci un valore da 1 a 300.");
		}
	}

	// biglietti numerati da 1, assegnati a rotazione: centrale, sinistra, destra
	public void assegnaPosti() {
		for (int biglietto = 1; biglietto <= spettatori; biglietto++) {
			int zona = biglietto % 3;

			if (zona == 1) {
				centrale[postiCentrale] = biglietto;
				postiCentrale++;
			} else if (zona == 2) {
				sinistra[postiSinistra] = biglietto;
				postiSinistra++;
			} else {
				destra[postiDestra] = biglietto;
				postiDestra++;
			}
		}
	}

	public void stampaRiepilogo() {
		System.out.print("Zona sinistra:");
		for (int i = 0; i < postiSinistra; i++) {
			System.out.print(" " + sinistra[i]);
		}
		System.out.println();

		System.out.print("Zona centrale:");
		for (int i = 0; i < postiCentrale; i++) {
			System.out.print(" " + centrale[i]);
		}
		System.out.println();

		System.out.print("Zona destra:");
		for (int i = 0; i < postiDestra; i++) {
			System.out.print(" " + destra[i]);
		}
		System.out.println();

		System.out.println("Assegnati " + postiSinistra + " posti a sinistra, " + postiCentrale
				+ " posti al centro, " + postiDestra + " posti a destra;");
		System.out.println("totale " + spettatori + " spettatori.");
	}
}