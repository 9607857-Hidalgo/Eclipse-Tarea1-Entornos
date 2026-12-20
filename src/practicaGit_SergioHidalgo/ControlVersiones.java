package practicaGit_SergioHidalgo;
import java.util.Scanner;
public class ControlVersiones {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner (System.in);
		int numero = 0;
		
		System.out.println("Inicio del proyecto");
		System.out.println("Trbajando con Git");
		
		System.out.println("Introducir un número entero:");
		numero = teclado.nextInt();
		
		System.out.println("El número introducido es " + numero);
		System.out.println("Cambio realizado desde GitHub");
		System.out.println("Estamos trabajando en ramaDatos");
		teclado.close();
	}

}
