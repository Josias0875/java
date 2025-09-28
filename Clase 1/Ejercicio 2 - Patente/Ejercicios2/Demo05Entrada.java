/* Escriba un programa para restringir la entrada de autos al centro de la ciudad: sólo
pasarán aquellos con patente par. Para ello se leen números de patentes, por cada una
debe informar en consola si el auto tiene o no permitido el paso. La lectura finaliza
cuando se ingresa la patente 0. Al finalizar, informar el porcentaje de autos que
ingresaron respecto al total de autos.*/
import java.util.Scanner; // Importar funcionalidad para entrada
public class Demo05Entrada
{
  public static void main(String[] args)
  {
    int patente,total=0,ingresaron=0;
    double porcentaje;
    Scanner in = new Scanner(System.in);      // Declarar el scanner e indicar que se leerá desde teclado
    System.out.print("Ingrese patente: ");
    patente = in.nextInt();
    total++;
    if(patente % 2 == 0){
        System.out.println("El auto con patente "+patente+" tiene permitido el paso");
        ingresaron++;
    }
    else{
        System.out.println("El auto con patente "+patente+" no tiene permitido el paso");
    }
    
    
    while(patente != 0){
        
        System.out.print("Ingrese patente: ");
        patente = in.nextInt();
        total++;
        if(patente % 2 == 0){
            System.out.println("El auto con patente "+patente+" tiene permitido el paso");
            ingresaron++;
        }
        else{
        System.out.println("El auto con patente "+patente+" no tiene permitido el paso");
        }
    }
    
    porcentaje = ((double) ingresaron / total)*100;
    System.out.println("El porcentaje de autos que ingresaron con respecto del total es: "+porcentaje);
    
    in.close();   // Cerrar el scanner
  }
}
