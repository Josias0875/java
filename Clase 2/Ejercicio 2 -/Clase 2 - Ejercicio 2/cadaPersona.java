
/**
 * Write a description of class Ejercicio2 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
/**2- Utilizando la clase Persona (ya implementada):
a) Realice un programa que almacene en un vector 15 personas. La información de cada
persona debe leerse de teclado.
    Luego de almacenar la información:
    b) Agregue un método que devuelva la cantidad de personas mayores de 65 años.
    c) Agregue un método que devuelva la representación de la persona con menor DNI.
    d) Muestre desde el programa principal la cantidad de personas mayores de 65 años y muestre
    también la representación por pantalla de una persona con menor DNI.*/
    
import java.util.Scanner;

public class cadaPersona
{
    public static void main (String[] args){
        Scanner in = new Scanner(System.in);
        int dni,edad,i;
        int mayores65;
        
        Persona menorDni;
        
        Persona[] p = new Persona[2]; // crear vector de objetos sin valores iniciales
        
        for (i = 0; i < p.length; i++) {
            p[i]=new Persona(); 
        }
        
        // Leer datos de cada persona
        for (i = 0; i < p.length; i++) {
            System.out.println("=== Persona " + (i + 1) + " ===");
            
        
            System.out.print("Ingrese su nombre: ");
            String nombre = in.nextLine();
            
            System.out.print("Ingrese su DNI: ");
            dni = in.nextInt();
        
            System.out.print("Ingrese su Edad: ");
            edad = in.nextInt();
            in.nextLine();
            p[i].setNombre(nombre);
            p[i].setDNI(dni);
            p[i].setEdad(edad);
        
            System.out.println(p[i].toString());
            
        }
        System.out.println("");
        for (i = 0; i < p.length; i++) {
            System.out.println(p[i].toString());             
        }
        //D):
        
        // b) cantidad de mayores de 65
        mayores65 = contarMayores65(p);
        System.out.println("\nCantidad de personas mayores de 65 años: " + mayores65);
        
        // c) persona con menor DNI
        menorDni = personaConMenorDNI(p);
        System.out.println("\nPersona con menor DNI:");
        System.out.println(menorDni.toString());
        in.close();
        
    }
    // b) Método para contar personas mayores de 65 
    public static int contarMayores65(Persona[] personas) {
        int contador = 0;
        for (int i = 0; i < personas.length; i++) {
            if (personas[i].getEdad() > 65) {
                contador++;
            }
        }
        return contador;
    }

    // c) Método para encontrar la persona con menor DNI 
    public static Persona personaConMenorDNI(Persona[] personas) {
        Persona menor = personas[0]; //hay al menos una persona
        for (int i = 1; i < personas.length; i++) {
            if (personas[i].getDNI() < menor.getDNI()) {
                menor = personas[i];
            }
        }
        return menor;
    }
}