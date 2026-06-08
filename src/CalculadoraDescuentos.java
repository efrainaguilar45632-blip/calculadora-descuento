
public class CalculadoraDescuentos {
     public double calcularPrecioFinal(double precioBase,
             String categoria,
             double descuento) {
         double impuesto = 0; 
         if (categoria.equals("ELECTRONICA")) {
             impuesto = 0.25;
         }else if (categoria.equals("ROPA")) {
             impuesto = 0.34;
         }else if (categoria.equals("HOGAR")){
             impuesto = 0.19;
         }
         double precioConImpuesto
                 =precioBase + (precioBase * impuesto);
         
         double precioFinal
                 =precioConImpuesto
                 - (precioConImpuesto * impuesto);
         
         return precioFinal;
         
     }
         
         
         
     
    
}
