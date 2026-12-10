class Magazzino
{
     Prodotto elencoProdotti [];
     int nProdotti;

     Magazzino (int MAX)
     {
          elencoProdotti = new Prodotto [MAX];
          nProdotti = 0;
     }

     boolean aggiungiProdotto (Prodotto p)
     {
          if (nProdotti >= elencoProdotti.length) return false;

          elencoProdotti[nProdotti] = p;

          nProdotti++;

          return true;
     }

     void stampaInventario ()
     {
          for (int i=0; i < nProdotti; i++)
          {
               System.out.println("Prodotto n" + (i+1) + ": " + elencoProdotti[i].toString());
          }
     }

     Prodotto cercaPerCodice (String c)
     {
          for (int i=0; i < nProdotti; i++)
          {
               if(elencoProdotti[i].codice.equalsIgnoreCase(c))
               {
                    return elencoProdotti[i];
               }
          }

          return null;
     }

     int cercaIndicePerCodice (String c)
     {
          for (int i=0; i < nProdotti; i++)
          {
               if(elencoProdotti[i].codice.equalsIgnoreCase(c))
               {
                    return i;
               }
          }

          return -1;
     }

     double calcolaValoreTotale ()
     {
          double tot = 0;

          for (int i=0; i < nProdotti; i++)
          {
               tot = tot + (elencoProdotti[i].prezzo * elencoProdotti[i].quantita);
          }

          return tot;
     }

     boolean aggiornaQuantita (String codice, int newQuantita)
     {
          if (cercaIndicePerCodice(codice) == -1) return false;

          if (newQuantita < 0) return false;

          elencoProdotti[cercaIndicePerCodice(codice)].quantita = newQuantita;

          return true;   
     }

     double trovaProdottoPiuCostoso ()
     {
          double maxPrezzo = 0;
          for (int i=0; i < nProdotti; i++)
          {
               if(elencoProdotti[i].prezzo > maxPrezzo)
               {
                    maxPrezzo = elencoProdotti[i].prezzo;
               }
          }

          if (maxPrezzo == 0)
          {
               return null;
          } else {
               return maxPrezzo;
          }
     }
}