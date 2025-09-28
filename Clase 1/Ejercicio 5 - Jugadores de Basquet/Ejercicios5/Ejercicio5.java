/*5- Escriba un programa que lea las alturas de los 15 
  jugadores de un equipo de básquet
y las almacene en un vector. Luego informe:
- la altura promedio
- la cantidad de jugadores con altura por encima del promedio
NOTA: Dispone de un esqueleto para este programa en Ej05Jugadores.java
*/
import java.util.Scanner;

public class Ejercicio5
{
    public static void main (String [] args)
    {
        //Paso 1: Declarar la variable vector de alturas
        double [] alturas;
        
        //Paso 2: Declarar indice y promedio (iniciarlo)
        int i,numeroJugador=0;
        int contador=0;
        double promedio=0;
        
        //Paso 3: Declarar y crear el scanner
        Scanner in = new Scanner(System.in);
        
        //Paso 4: Crear el vector para 15 valores
        alturas = new double[15];
        
        //Paso 5: Ingresar 15 numeros, cargarlos en el vector, ir calculando la suma
        
        System.out.println("Altura de los jugadores de basquet : ");
        for(i=0;i<15;i++){
            numeroJugador++;
            System.out.println("Jugador " + numeroJugador + " : ");
            alturas[i]=in.nextDouble();
            
            promedio = promedio + alturas[i];    
        }
        //Paso 6: Calcular el promedio
        promedio = (double)(promedio/15);    
        
        //Paso 7: Recorrer el vector, contar los números que 
        //son mayores que el promedio
        for(i=0;i<15;i++){
            if(alturas[i]>promedio){
                contador++;
            }
        }
        
        System.out.println("Los jugadores mayores al promedio(" + promedio + ") son : " + contador );
        
        
    }
}