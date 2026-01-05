import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Mi primer Programa en Java");

        Scanner teclado = new Scanner(System.in);

        //Pedir datos del aulumno
        System.out.println("Ingrese el nombre del alumno:");
        String nombre = teclado.nextLine();

        System.out.println("Ingrese la calificacion de la 1tarea");
        Double tarea = teclado.nextDouble();

        System.out.println("Ingrese la calificacion de la 2tarea");
        Double tarea2 = teclado.nextDouble();

        System.out.println("Ingrese la calificacion de la 3tarea");
        Double tarea3 = teclado.nextDouble();

        Double promedio = (tarea+tarea2+tarea3)/3;
        System.out.println("Su promedio es:"+promedio);


    }
}