/*4- Escriba un programa que imprima en consola el factorial de todos los 
 números entre 1 y 9. ¿Qué modificación debe hacer para imprimir el 
 factorial de los números impares solamente?*/
import java.util.Scanner;

public class Ejercicios4
{   
    
    public static void main (String[] args)
    {
        int numerin=9,numero,aux;
        int factorial=1;
        Scanner in = new Scanner(System.in);
        
        while(numerin>=1){
            factorial = 1;
            numero = numerin;
            aux=numero;
            if(numerin % 2 == 1){ //para ver los numeros impares 
                while(aux>=1){
                    factorial = factorial * aux;
                    aux--;
            
                }
                System.out.println("El factorial de "+numero+"! es : "+factorial);
            }
            numerin--;        
        }
        
    }
    
}


/*import java.util.Scanner;

public class ejercicio3{
    public static void main(String[] args){
        int numero,aux;
        int factorial=1;
        
        Scanner in = new Scanner(System.in);*/