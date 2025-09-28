import java.util.Scanner;

/**a) Implemente un programa que cargue un vector con los 325 partidos disputados en la

superliga 2018/2019.*/

public class ejercicio4{

    public static void main(String[] args){

        Scanner in = new Scanner(System.in);

        Partido []Partidos=new Partido[3];

        

        int i;

        String local,visitante;

        int golesLocal,golesVisitante,contadorRiver=0,contadorBoca=0;

        for(i=0;i<3;i++){

            Partidos[i]= new Partido();

        }

        System.out.println("Ingrese los 325 partidos de la superliga 2018/2019");

        for(i=0;i<3;i++){

            System.out.println("Ingrese el nombre del equipo Local: ");

            local = in.next();
            
            in.nextLine();

            

            System.out.println("Ingrese los goles del equipo Local: ");

            golesLocal = in.nextInt();

            

            

            System.out.println("Ingrese el nombre del equipo Visitante: ");

            visitante = in.next();

            in.nextLine();

            

            System.out.println("Ingrese los goles del equipo Visitante: ");

            golesVisitante = in.nextInt();

            

            Partidos[i].setLocal(local);

            Partidos[i].setVisitante(visitante);

            Partidos[i].setGolesLocal(golesLocal);

            Partidos[i].setGolesVisitante(golesVisitante);

            if((Partidos[i].getLocal().equals("River")) || (Partidos[i].getVisitante().equals( "River" ))){
                if(Partidos[i].getGanador().equals("River")) {
                    contadorRiver++; 
                }
            }
            if(Partidos[i].getLocal().equals("Boca")){
                contadorBoca = contadorBoca + Partidos[i].getGolesLocal();
            }
            

        }
        System.out.println("Cantidad de partidos que gano river es : " + contadorRiver);
        System.out.println("La cantidad de goles que hizo boca como local son : " + contadorBoca);
        
        in.close();
    }

}