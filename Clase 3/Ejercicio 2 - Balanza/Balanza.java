public class Balanza{
    double montoTotal;
    int item;

    public Balanza(){
        
    }
    
    public void iniciarCompra(){
        montoTotal=0.0;
        item=0;
    }
    
    public void registrarProducto(double pesoEnKg,double precioEnKg){
        montoTotal = montoTotal+(pesoEnKg*precioEnKg);
        item++;
    }
    public double devolverMontoAPagar(){
        return montoTotal;
    }
    
    public String devolverResumenDeCompra(){
        String Resumen=new String();
        Resumen = "Total a pagar "+ montoTotal +" por la compra de "+ item +" productos" ;       
        return Resumen;
    }
    
    

}