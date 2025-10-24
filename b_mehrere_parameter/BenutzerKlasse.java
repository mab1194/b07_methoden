public class BenutzerKlasse
{
   public static void main(String[] args)
   {  

      double a = 5;
      double b = 2;
      double h = 3;

      RaumRechner meinRaumRechner = new RaumRechner();
      
      double volumen = meinRaumRechner.berechneVolumen(a, b, h);
      
      System.out.println("Der Raum ist: " + volumen + " Kubikmeter gross");


      volumen = meinRaumRechner.berechneVolumen(4, 7, 2);
      
      System.out.println("Der Raum ist: " + volumen + " Kubikmeter gross");
      
      
            
     
         
   }
}