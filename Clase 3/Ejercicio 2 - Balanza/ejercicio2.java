import java.util.Scanner;

public class ejercicio2{

    public static void main(String[] args){
        
        Scanner in = new Scanner(System.in);
        int opcion,intento=0,numeroProducto=1;
        double peso,precio;
        
        System.out.println("Iniciando Balanza");
        Balanza b=new Balanza();
        
        do{
            if(intento == 0){
                System.out.println("Quiere iniciar una Compra? ");
            }
            else{
                System.out.println("ERROR: Elija una opcion de las mostradas");
                System.out.println("Quiere iniciar una Compra? ");
            }
            
            System.out.println("1- Si");
            System.out.println("2- No");
        
            opcion =in.nextInt();
            
        }
        while((opcion!=1) && (opcion!=2));//para seleccionar si o si una opcion de las que hay 
        if(opcion == 1){
            System.out.println("----INICIANDO COMPRA----");
            b.iniciarCompra();
            
            System.out.println("Producto numero "+numeroProducto+" :");
            
            System.out.println("Peso(en KG):");
            peso = in.nextDouble();
            
            while(peso != 0){
                System.out.println("Precio por KG:");
                precio = in.nextDouble();
                /**Ingreso Datos a la Balanza**/
                b.registrarProducto(peso,precio);

                /** Aumento el numero de producto*/
                numeroProducto++;
                System.out.println("");
                
                System.out.println("Producto numero "+numeroProducto+" :");
                
                System.out.println("Peso(en KG):");
                peso = in.nextDouble();
            }
            
            System.out.println("Fin de la compra ");
            System.out.println("");
            
            System.out.println("RESUMEN: ");
            
            System.out.println(b.devolverResumenDeCompra());
        }
        
        System.out.println("Muchas gracias...");
        System.out.println("----APAGANDO BALANZA----");
        
        
        
        
        
        
    }
}