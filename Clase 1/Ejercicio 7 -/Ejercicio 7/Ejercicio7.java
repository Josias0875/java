import java.util.Scanner;
/*7- Escriba un programa que simule el ingreso de personas a un banco. Cada persona
que ingresa indica la operación que desea realizar (0: “cobro de cheque”
 1: “depósito/extracción en cuenta” 2: “pago de impuestos o servicios” 
 3: “cobro de jubilación” 4:“cobro de planes”). 
La recepción de personas culmina cuando un empleado ingresa la operación 999 
(cierre del banco). Informar la cantidad de personas atendidas por cada
operación y la operación más solicitada.*/
public class Ejercicio7{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        String nombre;
        int opcion,i=0,op,masatendido=0,max=0;
        int []opciones;
        opciones = new int[4];
        for(i=0;i<4;i++){
            opciones[i]=0;
        }
        do{
            System.out.println("Hola bienvenido al ingreso del banco : ");
            System.out.println("Ingrese su nombre: ");
            nombre = in.next();
            do{
                System.out.println("Hola "+ nombre +" ingrese una de las siguientes operaciones: ");
                System.out.println("1: “depósito/extracción en cuenta”");
                System.out.println("2: “pago de impuestos o servicios”");
                System.out.println("3: “cobro de jubilación”");
                System.out.println("4: “cobro de planes”");
                System.out.println("Operacion: ");
                opcion = in.nextInt(); 
                if((opcion!=999)&&((opcion < 1) ||(opcion > 4))){
                    System.out.println("OPcion Incorrecta Intente Denuevo:");
                }
            }while((opcion!=999)&&((opcion < 1) ||(opcion > 4))); // aseguro opcion correcta
            
            if(opcion!=999){
                opciones[opcion-1]=opciones[opcion-1]+1;
            }
            
        }
        while(opcion!=999);
        System.out.println("Cierre del Banco ");
        for(i=0;i<4;i++){
            
            op=i+1;
            if(opciones[i]>masatendido){
                masatendido=opciones[i];
                max=op;
            }
            System.out.println("Persona Atendidas para la operacion "+op+" es : "+opciones[i]);
        }
        System.out.println("La operacion mas utilizada es la "+max);
    }
}