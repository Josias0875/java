/**6- Escriba un programa que defina una matriz de enteros de tamaño 10x10.
Inicialice la matriz con los primeros 100 números pares 
(ej: la posición 0,0 contendrá 0; la posición
0,1 contendrá 2; la posición 0,2 contendrá 4; así siguiendo).
Luego realice las siguientes operaciones:
- Mostrar el contenido de la matriz en consola.
- Calcular e informar la suma de todos los elementos almacenados entre las filas
2 y 9 y las columnas 0 y 3
- Generar un vector de 10 posiciones donde cada posición i contiene la suma de
los elementos de la columna i de la matriz.
- Lea un valor entero e indique si se encuentra o no en la matriz. En caso de
encontrarse indique su ubicación (fila y columna) en caso contrario imprima
“No se encontró el elemento”.
 */
import java.util.Scanner;

public class Ejercicio6
{
    public static void main (String[] args){
        
        Scanner in = new Scanner(System.in);        
        int [][]numeros;
        numeros = new int[10][10];
        int n=0,i=0,j=0,total=0,valor;
        int ubicacionColumna=0,ubicacionFila=0;
        boolean encontre=false;
        //numeros[i][j];
        for(i=0;i<10;i++){
            for(j=0;j<10;j++){
                numeros[i][j] = n*2;
                n++;
            }            
        }
        
        for(i=0;i<10;i++){
            for(j=0;j<10;j++){
                System.out.println("posicion ["+i+"]["+j+"] : "+numeros[i][j]);
                
            }            
        }
        //- Calcular e informar la suma de todos los elementos almacenados
        //entre las filas
        //2 y 9 y las columnas 0 y 3
        for(i=2;i<=9;i++){//filas
            for(j=0;j<=3;j++){ //columnas
                total = total + numeros[i][j];
                
            }            
        }
        //informe
        System.out.println("Total entre las filas 2 y 9 ,y las columnas 0 y 3: "+total); 
        
        /*- Generar un vector de 10 posiciones donde cada posición i 
         * contiene la suma de
        los elementos de la columna i de la matriz.*/
        int []vector;
        vector = new int[10];
        
        for(i=0;i<10;i++){
            vector[i]=0;
            for(j=0;j<10;j++){
                vector[i] = vector[i] + numeros[i][j];
                
            }            
        }
        System.out.println(" ");        
        for(i=0;i<10;i++){
            System.out.println("Total posicion "+i+" : "+vector[i]);
        }
        
        
        
        /*- Lea un valor entero e indique si se encuentra o no en la matriz.
         * En caso de encontrarse indique su ubicación (fila y columna)
         * en caso contrario imprima
         * “No se encontró el elemento”.*/
        System.out.println("Ingrese un numero a buscar en la matriz: ");
        valor = in.nextInt();
        for(i=0;i<10;i++){
            for(j=0;j<10;j++){
                if(valor == numeros[i][j]){
                    encontre=true;
                    ubicacionFila=i;
                    ubicacionColumna=j;
                    i=10;
                    j=10;
                }
            }
            if(((i==9)&&(j==10))&&(!encontre)){
                System.out.println("No se encontró el elemento");
            }
        }
        if(encontre){
            System.out.println("Se encontro y esta en la poscicion : ["+ubicacionFila+"]["+ubicacionColumna+"] ");
        }
        
    }
}