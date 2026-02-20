import java.util.Scanner;
	
	public class NombreEdad {
		public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Bienvenido!");
		System.out.println("Por favor  escriba su primer nombre: ");
		String nombre =sc.nextLine();
		String sexoTemp =sc.nextLine();
		System.out.println("El sexo es: " + sexoTemp.substring(0,1));
		
		}		
}
