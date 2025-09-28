
/**
 * Write a description of class crearPersona here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
import java.util.Scanner;

public class crearPersona
{
    public static void main (String[] args){
        Scanner in = new Scanner(System.in);
        Persona p = new Persona(); // crear objeto sin valores iniciales
        int dni,edad;
        
        System.out.print("Ingrese su nombre: ");
        String nombre = in.nextLine();
        p.setNombre(nombre);
        
        System.out.print("Ingrese su DNI: ");
        dni = in.nextInt();
        
        System.out.print("Ingrese su Edad: ");
        edad = in.nextInt();
        
        p.setNombre(nombre);
        p.setDNI(dni);
        p.setEdad(edad);
        
        System.out.println(p.toString());
    }
    
}