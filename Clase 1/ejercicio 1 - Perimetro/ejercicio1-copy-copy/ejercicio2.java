import java.util.Scanner;
public class ejercicio2{
    public static void main (String[] args){
    int patente,totalAutos = 0, ingresaron = 0;
    Scanner in = new Scanner(System.in);
    System.out.println("Ingrese el numero de patente : ");
    patente = in.nextInt();
    
    while(patente != 0 ){
        totalAutos++;
        if(patente % 2 == 0){
            ingresaron++;
        }
        System.out.println("Ingrese el numero de patente : ");
        patente = in.nextInt();      
    }
    double porcentaje=(double)ingresaron/totalAutos;
    System.out.println("El porcentaje de autos ingresados es : " + porcentaje);
    in.close();
    }
}