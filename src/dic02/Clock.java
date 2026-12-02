package dic02;

public class Clock {
	public int ore;
	public int minuti;
	
	public void displayPartOfDay() {
		if (ore >= 06 && ore <= 11 && minuti >= 0 && minuti <= 59) {
			System.out.println("Sono le " + ore + ":" + minuti + " del mattino");
		} else if (ore >= 12 && ore <= 17 && minuti >= 0 && minuti <= 59) {
			System.out.println("Sono le " + ore + ":" + minuti + " del pomeriggio");
		} else if (ore >= 18 && ore <= 22 && minuti >= 0 && minuti <= 59) {
			System.out.println("Sono le " + ore + ":" + minuti + " della sera");
		} else if (ore == 23 && minuti >= 0 && minuti <= 59) {
			System.out.println("Sono le " + ore + ":" + minuti + " della notte");
		} else if (ore <= 05 && minuti >= 0 && minuti <= 59) {
			System.out.println("Sono le " + ore + ":" + minuti + " della notte");
		} else {
			System.out.println("Orario inesistente");
		}
	}
}
