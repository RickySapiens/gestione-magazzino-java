class Magazzino
{
     Prodotto elencoProdotti [];
     int nProdotti;

     Magazzino (int MAX)
     {
          elencoProdotti = new elencoProdotti [MAX];
          nProdotti = 0;
     }

     boolean aggiungiProdotto (Prodotto p)
     {
          if (nProdotti >= nProdotti) return false;

          elencoProdotti[nProdotti] = p;

          nProdotti++;

          return true;
     }

     void stampaInventario ()
     {
          for (int i=0; i < nProdotti; i++)
          {
               System.out.println("Prodotto n" + (i+1) + ": " + elencoProdotti[i])
          }
     }

     Prodotto cercaPerCodice (String c)
     {
          for (int i=0; i < nProdotti; i++)
          {
               if(elencoProdotti[i].codice.equalsIsIgnoreCase(c))
               {
                    return elencoProdotti[i];
               }
          }

          return null;
     }
}