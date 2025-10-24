// b07_methode
//c_interne_methode

public class Arbeitsteilung
{
   public static void main(String[] args)
   {
      int x = 5;        // Deklaration und Initialisierung
                        // einer Variablen vom Typ int.
      int y = 13;       // ebenso
      int z = 17;       // ebenso

      int q1, q2, q3;
      
      // Der Methode quadriere() wird der AKTUALPARAMETER x
      // (auch als Argument bezeichnet) uebergeben.
      // Der RUECKGABEWERT wird der Variablen q1 zugewiesen:      

      q1 = quadriere(x);
      System.out.println(q1);
      
      // Nun wird der Methode quadriere() der
      // AKTUALPARAMETER y uebergeben.
      // Die gleich Methode wie eben wird jetzt also mit
      // einem anderen Parameter aufgerufen.
      // Der RUCKGABEWERT wird der Variablen q2 zugewiesen.

      q2 = quadriere(y);
      System.out.println(q2);
      
      q3 = quadriere(z);
      System.out.println(q3);
   }
   
   /**
   * Da die Methode quadriere () OHNE Bezug zu einem OBJEKT
   * benutzt wird; muss sie als static gekennzeichnet werden.
   */
   
   public static int quadriere(int p)
   {
      // p ist der Name des FORMALPARAMETERS.
      
      // Die Variable r ist eine lokale Variable;
      int r;
   
      // Hier wird die eigentliche Arbeit geleistet:
      r = p * p;
      
      // Hier wird der RUECKGABEWERT zurueck gegeben:      
      return r;
   }
}