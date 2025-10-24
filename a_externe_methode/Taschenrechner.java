// b07_methode
// a_externe_methode

public class Taschenrechner
{
   public int quadriere(int zahl)
   {
      int ergebnis;
   
      ergebnis = zahl * zahl;

      return ergebnis;
   }
   /*
   *Dies ist ein Dokumentationskommentar
   *der Ordner resources koennen in den Ordner
   *docs verschoben werden. Alle anderen Dateien
   *die javadoc erzeugt hat, koennen geloescht werden. 
   *
   *Hier wird die Methodequadriere implementiert.
   *Methoden werden auch als Operationen bezeichnet.
   *Ein veralteter Begriff für "Methode" ist die "Prozedur".
   *Eine Methode, die den zustand des Objekts nicht
   *aendert , wird auch als "Funktion" bezeichnet.
   */

   public int potenz(int basis, int exponent)
   {
      int ergebnis = 0;
      
      if(exponent == 0)
      {
         ergebnis = 1;
             
      }
      else if(exponent == 1)
      {
         ergebnis = basis;
      
      }
      else if (exponent >= 2)
      {  
         ergebnis = basis;

         for (int i = 2; i <= exponent; i++)
         {  
            
            ergebnis = ergebnis * basis;
         }
         
      }
      
      return ergebnis;
   }
   public int wurzel(int zahl, wurzelZahl)
   {
      while(wurzel>(zahl + 0.001 || wurzel<(zahl - 0.001)
   }
}