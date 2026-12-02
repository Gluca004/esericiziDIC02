package dic02;

public class Data {

	public int giorno;
	
	public void calcolaGiorno() {
		switch(giorno) {
		case 1: System.out.println("Oggi è lunedì");
		break;
		
		case 2: System.out.println("Oggi è Martedì");
		break;
		
		case 3: System.out.println("Oggi è Mercoledì");
		break;
		
		case 4: System.out.println("Oggi è Giovedì");
		break;
		
		case 5: System.out.println("Oggi è Venerdì");
		break;
		
		case 6: System.out.println("Oggi è Sabato");
		break;
		
		case 7: System.out.println("Oggi è Domenica");
		break;
		
		default: System.out.println("Giorno non valido.");
		break;
		}
	}
	
	public void mostraGiorno() {
		calcolaGiorno();
	}
}
