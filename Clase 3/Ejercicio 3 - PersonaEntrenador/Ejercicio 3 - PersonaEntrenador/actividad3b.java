import java.util.Scanner;

public class actividad3b{
    public static void main(String[] args){
    Scanner in = new Scanner(System.in);
    String nombre;
    double sueldo;
    int campeonatos;
    Persona entrenador = new Persona();
    System.out.println(" ingrese el nombre del entrenador: ");
    nombre = in.next();
    in.nextLine();
    System.out.println(" ingrese el sueldo que gana el entrenador: ");
    sueldo = in.nextDouble();
    System.out.println(" ingrese la cantidad de campeonatos que gano: ");
    campeonatos = in.nextInt();
    entrenador.setNombre(nombre);
    entrenador.setCampeonatos(campeonatos);
    entrenador.setSueldo(sueldo);
    System.out.println(entrenador.tosString());
    in.close();
    }
}