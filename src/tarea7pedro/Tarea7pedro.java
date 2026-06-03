/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tarea7pedro;

/**
 *
 * @author pedro
 */
public class Tarea7pedro {
    
    //Constantes
     private static final double DESCUENTO_COMPRA = 5;
     private static final double DESCUENTO_MAYOR = 0.8;
     private static final double DESCUENTO_MENOR = 0.95;

  public void aplicarDescuento(double precioProducto, int numProductos){
      double totalPagar;
      
      if (numProductos > 3)
          precioProducto -= 5;
      
      if(numProductos != 0){
         totalPagar = precioProducto * 0.8;
            mostrarResultado(totalPagar);
      } else {
          totalPagar = precioProducto * 0.95;
            mostrarResultado(totalPagar);
      }
  } 

    private void mostrarResultado(double Total) {
        System.out.println("El total a pagar es:" + Total);
        System.out.println("Enviado");
    }
     
    
     
     
   
  
    public static void main(String[] args) {
        Tarea7pedro miCarrito = new Tarea7pedro();
        miCarrito.aplicarDescuento(100, 5);
    }
    
}
