// b07_methode
// a_externe_methode

public class BenutzerKlasse
{
   public static void main(String [] args)
   {
      Taschenrechner meinRechner;
      meinRechner = new Taschenrechner();

      int x = 5;
      int y = 13;
      int z = 17;
      
      int q1, q2, q3;

      q1 = meinRechner.quadriere(x);

      System.out.println(q1);

      q1 = meinRechner.potenz(x,y);

      System.out.println(q1);
       
   }   
}