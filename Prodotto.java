class Prodotto
{
     private String codice;
     private String nome;
     private double prezzo;
     private int quantita;

     Prodotto (String c, String n, double p, int q)
     {
          codice = c;
          nome = n;
          prezzo = p;
          quantita = q;
     }

     String getCodice ()
     {
          return codice;
     }

     String getNome ()
     {
          return nome;
     }

     double getPrezzo ()
     {
          return prezzo;
     }

     int getQuantita ()
     {
          return quantita;
     }

     void setPrezzo (double p)
     {
          prezzo = p;
     }

     void setQuantita (int q)
     {
          quantita = q;
     }

     public String toString()
     {
          return nome + "(" + codice + ")\nPrezzo: " + prezzo + "€\nQuantita: " + quantita;
     }
}