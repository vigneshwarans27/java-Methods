package javamethods;

 class Animaltest{
	 
	 void sound() {
		 System.out.println("animal make a sound");
	 }
 } 
	 
	 class dog extends Animaltest{
		
		void sound() {
			System.out.println("bow bow");
		}
	 }
	 
public class Animal{
	public static void main(String[] args) {
		Animaltest myanimal = new Animaltest();
		Animaltest mydog = new dog();
		
		myanimal.sound();
		mydog.sound();
		
		

	}
}	


