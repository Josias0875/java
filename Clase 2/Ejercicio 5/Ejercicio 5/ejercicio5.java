import java.util.Scanner;

public class ejercicio5{

    public static void main(String[] args){

        Scanner in = new Scanner(System.in);
        
        String []Carga=new String[10];
        int i;
        String FirstWord = "";
        for(i=0;i<10;i++){
            System.out.println("Ingrese la palabra numero "+(i+1)+" :");
            Carga[i] = in.next();
            in.nextLine();
            
            FirstWord = FirstWord + Carga[i].charAt(0);
        
        }
        System.out.println(" La palabra oculta es : " + FirstWord + ".");
        in.close();
    }
}