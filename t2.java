package types;

public class Lion extends Parentex {

	void care() {
		System.out.println("Lion taking care of cub");
	}

	public static void main(String[] args) {
		Lion l = new Lion();
		l.hunt();
	}
}