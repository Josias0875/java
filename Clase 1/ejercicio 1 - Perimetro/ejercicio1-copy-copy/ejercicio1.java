import java.util.Scanner;
public class ejercicio1{
    public static void main (String[] args){
    // declaracion de mis variables 
    double a,b,c;
    Scanner in = new Scanner(System.in);
    System.out.println(" ingrese el lado a del triangulo :");
    a = in.nextDouble();
    System.out.println(" ingrese el lado b del triangulo :");
    b = in.nextDouble();
    System.out.println(" ingrese el lado c del triangulo :");
    c = in.nextDouble();
    if ((a < b + c) && (b < a + c) && (c < a + b)){
    double perimetro = a + b + c;    
    System.out.println(" el triangulo cumple y su perimetro es" + perimetro);
    }
    else System.out.println(" el triangulo no cumple con las condiciones de triangulo ");
    
    in.close();
    }
}