package cinema;

public class Cinema {

	// il numero di spettatori e' incapsulato: si cambia solo con il setter
	private int spettatori;

	// numeri dei biglietti di ogni zona, scritti uno dopo l'altro:
	// occupano memoria solo per i biglietti davvero assegnati
	private StringBuilder sinistra = new StringBuilder();
	private StringBuilder centrale = new StringBuilder();
	private StringBuilder destra = new StringBuilder();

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

	public StringBuilder getSinistra() {
		return sinistra;
	}

	public void setSinistra(StringBuilder sinistra) {
		if (sinistra != null) {
			this.sinistra = sinistra;
		} else {
			System.out.println("Elenco dei biglietti non valido.");
		}
	}

	public StringBuilder getCentrale() {
		return centrale;
	}

	public void setCentrale(StringBuilder centrale) {
		if (centrale != null) {
			this.centrale = centrale;
		} else {
			System.out.println("Elenco dei biglietti non valido.");
		}
	}

	public StringBuilder getDestra() {
		return destra;
	}

	public void setDestra(StringBuilder destra) {
		if (destra != null) {
			this.destra = destra;
		} else {
			System.out.println("Elenco dei biglietti non valido.");
		}
	}

	public int getPostiSinistra() {
		return postiSinistra;
	}

	// ogni zona ha 100 posti
	public void setPostiSinistra(int postiSinistra) {
		if (postiSinistra >= 0 && postiSinistra <= 100) {
			this.postiSinistra = postiSinistra;
		} else {
			System.out.println("Posti a sinistra non validi: da 0 a 100.");
		}
	}

	public int getPostiCentrale() {
		return postiCentrale;
	}

	public void setPostiCentrale(int postiCentrale) {
		if (postiCentrale >= 0 && postiCentrale <= 100) {
			this.postiCentrale = postiCentrale;
		} else {
			System.out.println("Posti al centro non validi: da 0 a 100.");
		}
	}

	public int getPostiDestra() {
		return postiDestra;
	}

	public void setPostiDestra(int postiDestra) {
		if (postiDestra >= 0 && postiDestra <= 100) {
			this.postiDestra = postiDestra;
		} else {
			System.out.println("Posti a destra non validi: da 0 a 100.");
		}
	}

	// biglietti numerati da 1, assegnati a rotazione: centrale, sinistra, destra
	public void assegnaPosti() {
		for (int biglietto = 1; biglietto <= getSpettatori(); biglietto++) {
			int zona = biglietto % 3;

			if (zona == 1) {
				setCentrale(getCentrale().append(" ").append(biglietto));
				setPostiCentrale(getPostiCentrale() + 1);
			} else if (zona == 2) {
				setSinistra(getSinistra().append(" ").append(biglietto));
				setPostiSinistra(getPostiSinistra() + 1);
			} else {
				setDestra(getDestra().append(" ").append(biglietto));
				setPostiDestra(getPostiDestra() + 1);
			}
		}
	}

	public void stampaRiepilogo() {
		System.out.println("Zona sinistra:" + getSinistra());
		System.out.println("Zona centrale:" + getCentrale());
		System.out.println("Zona destra:" + getDestra());

		System.out.println("Assegnati " + getPostiSinistra() + " posti a sinistra, " + getPostiCentrale()
				+ " posti al centro, " + getPostiDestra() + " posti a destra;");
		System.out.println("totale " + getSpettatori() + " spettatori.");
	}
}