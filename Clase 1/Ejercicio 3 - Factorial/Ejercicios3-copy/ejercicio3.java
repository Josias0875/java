/*3- Escriba un programa que imprima en consola el factorial de 
 un número N (ingresado por teclado, N > 0). Ejemplo:
 para N=5 debería imprimir 5! = 120
   */
  import java.util.Scanner;

public class ejercicio3{
    public static void main(String[] args){
        int numero,aux;
        int factorial=1;
        
        Scanner in = new Scanner(System.in);
        
        System.out.println("Ingrese un numero: ");
        numero = in.nextInt();
        aux=numero;
        while(aux>=1){
            factorial = factorial * aux;
            aux--;
            
        }
        
        System.out.println("El factorial de "+numero+"! es : "+factorial);
        
    }
}


/*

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

*/