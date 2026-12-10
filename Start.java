import java.util.*;

class Start 
{
     public static void main (String args[])
     {
          Magazzino magazzino = new Magazzino (10);
          Scanner key = new Scanner(System.in);

          magazzino.elencoProdotti[0] = new Prodotto ("AB123", "Caffè in grani", 8.50, 20);
          magazzino.elencoProdotti[1] = new Prodotto("P001", "Penna blu", 1.20, 100);
          magazzino.elencoProdotti[2] = new Prodotto("MN45", "Monitor 24 pollici", 149.90, 5);

          magazzino.nProdotti = 3;

          int sceltaMenu;
          
          do {
               System.out.println("----------- MENU -----------");
               System.out.println("Inserisci:");
               System.out.println("1. Inserire un nuovo prodotto");
               System.out.println("2. Visualizzare l'intero inventario");
               System.out.println("3. Cercare un prodotto per codice");
               System.out.println("4. Modificare la quantita' di un prodotto");
               System.out.println("5. Valore totale e prodotto piu' costoso");
               System.out.println("0. Uscire dal programma");
               System.out.print("Scelta: "); 
                    sceltaMenu = key.nextInt();
                    key.nextLine();
               System.out.println("----------------------------");

               switch(sceltaMenu)
               {
                    case 1:
                         System.out.print("Codice: ");
                              String codice = key.nextLine();

                         System.out.print("Nome: ");
                              String nome = key.nextLine();

                         System.out.print("Prezzo: ");
                              double prezzo = key.nextDouble();

                         System.out.print("Quantita': ");
                              int quantita = key.nextInt();

                         key.nextLine();

                         Prodotto p = new Prodotto (codice, nome, prezzo, quantita);
                         if (magazzino.aggiungiProdotto(p) == true)
                         {
                              System.out.println("Prodotto aggiunto!");
                         } else {
                              System.out.println("Magazzino pieno!");
                         }

                         break;
                    case 2:
                         magazzino.stampaInventario();

                         break;
                    case 3:
                         System.out.print("Codice: ");
                              codice = key.nextLine();

                         System.out.println(magazzino.cercaPerCodice(codice));
                         break;
                    case 4:
                         System.out.print("Codice: ");
                              codice = key.nextLine();
                              
                         System.out.print("Quantita': ");
                              quantita = key.nextInt();
                         
                         key.nextLine();

                         if (magazzino.aggiornaQuantita(codice, quantita) == true)
                         {
                              System.out.println("Quantita' aggiornata!");
                         } else {
                              System.out.println("Non e' stato possibile aggiornare la quantita'!");
                         }
                         break;
                    case 5:
                         System.out.println("Valore totale: " + magazzino.calcolaValoreTotale());
                         System.out.println("Prezzo piu' alto: " + magazzino.trovaProdottoPiuCostoso());
                         
                         break;
                    case 0:
                         System.out.println("Arrivederci!");

                         
                         break;
                    default:
                         System.out.println("Scelta non valida!");
               } 
          } while (sceltaMenu != 0);
     }
}