/** Modifique la clase Persona (del ejercicio 2 de la clase 2) para representar entrenadores de
 un club de fútbol. Un entrenador se caracteriza por su nombre, sueldo básico y la cantidad de
 campeonatos ganados.
 ▪ Definamétodospara obtener/modificar el valor de cada atributo.
 ▪ Defina el método calcularSueldoACobrar que calcula y devuelve el sueldo a cobrar por el
 entrenador. El sueldo se compone del sueldo básico, al cual se le adiciona un plus por
 campeonatos ganados (5000 pesos si ha ganado entre 1 y 4 campeonatos; 30.000 pesos si
 ha ganado entre 5 y 10 campeonatos; 50.000 pesos si ha ganado más de 10 campeonatos).
 **/

public class Persona{
 String nombre;
 double sueldo;
 int campeonatos;
 
 public Persona () {
    }
 
 public Persona (String suNombre, double suSueldo, int cantCampeonatos) {
     nombre = suNombre;
     sueldo = suSueldo;
     campeonatos = cantCampeonatos;
    }  
   
 public void setSueldo (double suSueldo) {
    if ((campeonatos <= 4) && (campeonatos >= 1))
      sueldo = suSueldo + 5000;
    else if ((campeonatos <= 10) && (campeonatos >= 5))
            sueldo = suSueldo + 30000;
         else if (campeonatos > 10)
                sueldo = suSueldo + 50000;
               else sueldo = suSueldo;
    return;
  }  
   
 public void setCampeonatos (int cantCampeonatos){
    campeonatos = cantCampeonatos;
    return;
    }  
   
 public void setNombre(String suNombre){
    nombre = suNombre;
    }  
   
 public String getNombre (){
    return nombre;
    }  
   
  public double getSueldo (){
    return sueldo;
    }
   
  public int getCampeonatos (){
    return campeonatos;
    }
 
  public String tosString (){
    String aux = " El nombre del entrenador" + nombre + " sueldo " + sueldo + ", Gano:" + campeonatos + " campeonatos.";
    return aux;
    }  
}